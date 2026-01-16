package ru.gudoshnikova.vacation_calculator.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO ответа с описанием ошибки.
 */
@Data
@AllArgsConstructor
public class ErrorResponseDto {

    /**
     * Сообщение об ошибке
     */
    private String message;
}