package ru.gudoshnikova.vacation_calculator.calendar.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.gudoshnikova.vacation_calculator.calendar.WorkingDaysCalculator;
import ru.gudoshnikova.vacation_calculator.calendar.api.VacationCalculationStrategy;
import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateRequestDto;

import java.time.LocalDate;

/**
 * Реализация стратегии расчёта отпускных по умолчанию.
 * Если заданы даты отпуска — рассчитывает количество рабочих дней
 * с учётом выходных и праздничных дней.
 * Если даты не заданы — использует указанное количество дней отпуска.
 */
@Component
@RequiredArgsConstructor
public class DefaultVacationCalculationStrategy implements VacationCalculationStrategy {

    private final WorkingDaysCalculator workingDaysCalculator;

    @Override
    public int calculate(VacationCalculateRequestDto request) {
        LocalDate startDate = request.getStartDate();
        LocalDate endDate = request.getEndDate();

        if (startDate != null && endDate != null) {
            return workingDaysCalculator.calculate(startDate, endDate);
        }
        return request.getVacationDays();
    }
}