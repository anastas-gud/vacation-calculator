package ru.gudoshnikova.vacation_calculator.calendar;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.MonthDay;
import java.util.Set;

/**
 * Конфигурационные свойства календаря.
 * Содержит перечень праздничных дней, не участвующих в расчёте рабочих дней.
 */
@ConfigurationProperties(prefix = "calendar")
@Getter
@Setter
@Component
public class CalendarProperties {

    /**
     * Набор праздничных дней в формате MonthDay (день и месяц без года).
     */
    private Set<MonthDay> holidays;
}