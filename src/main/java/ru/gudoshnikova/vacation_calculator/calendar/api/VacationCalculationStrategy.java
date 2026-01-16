package ru.gudoshnikova.vacation_calculator.calendar.api;

import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateRequestDto;

/**
 * Стратегия расчёта количества оплачиваемых дней отпуска.
 */
public interface VacationCalculationStrategy {

    /**
     * Выполняет расчёт количества оплачиваемых дней отпуска.
     *
     * @param request параметры расчёта отпускных
     * @return количество оплачиваемых дней
     */
    int calculate(VacationCalculateRequestDto request);
}