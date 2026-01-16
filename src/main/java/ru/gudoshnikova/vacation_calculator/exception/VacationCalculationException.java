package ru.gudoshnikova.vacation_calculator.exception;

/**
 * Кастомное исключение для ошибок бизнес-логики в расчете отпускных.
 */
public class VacationCalculationException extends RuntimeException {

    public VacationCalculationException(String message) {
        super(message);
    }
}