package ru.gudoshnikova.vacation_calculator.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.gudoshnikova.vacation_calculator.calendar.api.VacationCalculationStrategy;
import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateRequestDto;
import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateResponseDto;
import ru.gudoshnikova.vacation_calculator.calendar.WorkingDaysCalculator;
import ru.gudoshnikova.vacation_calculator.exception.VacationCalculationException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Сервис для расчёта отпускных выплат.
 * Содержит бизнес-логику и валидацию входных данных.
 */
@Service
@RequiredArgsConstructor
public class VacationPayService {

    /**
     * Среднее количество календарных дней в месяце
     */
    public final static BigDecimal AVERAGE_DAYS_IN_MONTH = BigDecimal.valueOf(29.3);

    public final VacationCalculationStrategy vacationCalculationStrategy;

    /**
     * Выполняет расчёт отпускных.
     *
     * @param request параметры расчёта
     * @return результат расчёта
     */
    public VacationCalculateResponseDto calculate(VacationCalculateRequestDto request) {
        validateVacationCalculateRequest(request);

        BigDecimal averageDailyEarnings = request.getAverageSalary()
                .divide(AVERAGE_DAYS_IN_MONTH, 2, RoundingMode.HALF_UP);

        int workingDays = vacationCalculationStrategy.calculate(request);

        BigDecimal result = averageDailyEarnings.multiply(BigDecimal.valueOf(workingDays));
        return new VacationCalculateResponseDto(result);
    }

    /**
     * Выполняет бизнес-валидацию параметров расчёта.
     */
    private void validateVacationCalculateRequest(VacationCalculateRequestDto request) {
        boolean hasDays = request.getVacationDays() != null;
        boolean hasDates = request.getStartDate() != null && request.getEndDate() != null;

        if (!hasDays && !hasDates) {
            throw new VacationCalculationException("You must specify either " +
                    "the number of vacation days or the start and end dates.");
        }

        if (hasDays && hasDates) {
            throw new VacationCalculationException("You cannot specify " +
                    "the number of vacation days and dates at the same time.");
        }

        if (hasDates && request.getEndDate().isBefore(request.getStartDate())) {
            throw new VacationCalculationException("The end date of the vacation " +
                    "cannot be earlier than the start date.");
        }
    }
}