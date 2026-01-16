package ru.gudoshnikova.vacation_calculator.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

/**
 * DTO ответа с результатом расчёта отпускных.
 */
@Data
@AllArgsConstructor
public class VacationCalculateResponseDto {

    /**
     * Сумма отпускных
     */
    private BigDecimal vacationPay;
}