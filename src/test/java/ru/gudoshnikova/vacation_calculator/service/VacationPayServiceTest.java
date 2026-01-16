package ru.gudoshnikova.vacation_calculator.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.gudoshnikova.vacation_calculator.calendar.WorkingDaysCalculator;
import ru.gudoshnikova.vacation_calculator.calendar.api.VacationCalculationStrategy;
import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateRequestDto;
import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateResponseDto;
import ru.gudoshnikova.vacation_calculator.exception.VacationCalculationException;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VacationPayServiceTest {

    @Mock
    private VacationCalculationStrategy vacationCalculationStrategy;

    @InjectMocks
    private VacationPayService vacationPayService;

    @Test
    @DisplayName("Должен корректно рассчитывать отпускные по количеству дней")
    void shouldCalculateVacationPayByDays() {
        VacationCalculateRequestDto request = new VacationCalculateRequestDto();
        request.setAverageSalary(BigDecimal.valueOf(60000));
        request.setVacationDays(10);

        when(vacationCalculationStrategy.calculate(request)).thenReturn(10);

        VacationCalculateResponseDto response = vacationPayService.calculate(request);

        assertEquals(new BigDecimal("20477.80"),
                response.getVacationPay());
    }

    @Test
    @DisplayName("Должен рассчитывать отпускные по диапазону дат с учетом рабочих дней")
    void shouldCalculateVacationPayByDates() {
        VacationCalculateRequestDto request = new VacationCalculateRequestDto();
        request.setAverageSalary(BigDecimal.valueOf(60000));
        request.setStartDate(LocalDate.of(2026, 1, 1));
        request.setEndDate(LocalDate.of(2026, 1, 31));

        when(vacationCalculationStrategy.calculate(
                request)).thenReturn(15);

        VacationCalculateResponseDto response = vacationPayService.calculate(request);

        assertEquals(
                new BigDecimal("30716.70"),
                response.getVacationPay());
    }

    @Test
    @DisplayName("Должен использовать WorkingDaysCalculator при расчете по датам")
    void shouldUseWorkingDaysCalculatorWhenDatesProvided() {
        VacationCalculateRequestDto request = new VacationCalculateRequestDto();
        request.setAverageSalary(BigDecimal.valueOf(60000));
        request.setStartDate(LocalDate.of(2026, 3, 1));
        request.setEndDate(LocalDate.of(2026, 3, 10));

        when(vacationCalculationStrategy.calculate(request))
                .thenReturn(5);

        vacationPayService.calculate(request);

        verify(vacationCalculationStrategy)
                .calculate(request);
    }

    @Test
    @DisplayName("Должен выбрасывать исключение, если не указаны ни дни, ни даты")
    void shouldThrowExceptionWhenNoDaysAndNoDatesProvided() {
        VacationCalculateRequestDto request = new VacationCalculateRequestDto();
        request.setAverageSalary(BigDecimal.valueOf(60000));

        VacationCalculationException exception = assertThrows(
                VacationCalculationException.class,
                () -> vacationPayService.calculate(request));

        assertEquals(
                "You must specify either the number of vacation days or the start and end dates.",
                exception.getMessage());
    }

    @Test
    @DisplayName("Должен выбрасывать исключение, если дата окончания раньше даты начала")
    void shouldThrowExceptionWhenEndDateBeforeStartDate() {
        VacationCalculateRequestDto request = new VacationCalculateRequestDto();
        request.setAverageSalary(BigDecimal.valueOf(60000));
        request.setStartDate(LocalDate.of(2026, 5, 10));
        request.setEndDate(LocalDate.of(2026, 5, 1));

        VacationCalculationException exception = assertThrows(
                VacationCalculationException.class,
                () -> vacationPayService.calculate(request));

        assertEquals(
                "The end date of the vacation cannot be earlier than the start date.",
                exception.getMessage());
    }

    @Test
    @DisplayName("Должен выбрасывать исключение, если указаны и дни отпуска, и даты")
    void shouldThrowExceptionWhenDaysAndDatesProvidedTogether() {
        VacationCalculateRequestDto request = new VacationCalculateRequestDto();
        request.setAverageSalary(BigDecimal.valueOf(60000));
        request.setVacationDays(5);
        request.setStartDate(LocalDate.of(2026, 6, 1));
        request.setEndDate(LocalDate.of(2026, 6, 10));

        VacationCalculationException exception = assertThrows(
                VacationCalculationException.class,
                () -> vacationPayService.calculate(request));

        assertEquals(
                "You cannot specify the number of vacation days and dates at the same time.",
                exception.getMessage());
    }
}