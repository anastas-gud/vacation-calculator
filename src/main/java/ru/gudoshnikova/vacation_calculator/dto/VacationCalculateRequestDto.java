package ru.gudoshnikova.vacation_calculator.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO запроса на расчёт отпускных.
 */
@Data
public class VacationCalculateRequestDto {

    /**
     * Средняя зарплата за 12 месяцев
     */
    @NotNull(message = "averageSalary is required")
    @Positive(message = "averageSalary must be positive")
    private BigDecimal averageSalary;

    /**
     * Количество дней отпуска
     */
    @Positive(message = "vacationDays must be positive")
    private Integer vacationDays;

    /**
     * Дата начала отпуска
     */
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDate startDate;

    /**
     * Дата окончания отпуска
     */
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDate endDate;
}