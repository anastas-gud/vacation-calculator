package ru.gudoshnikova.vacation_calculator.config;

import org.springframework.boot.context.properties.ConfigurationPropertiesBinding;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.time.MonthDay;
import java.time.format.DateTimeFormatter;

/**
 * Конвертер для преобразования строкового представления даты
 * в формате dd.MM в объект MonthDay.
 * Используется при биндинге конфигурационных свойств.
 */
@Component
@ConfigurationPropertiesBinding
public class MonthDayConverter implements Converter<String, MonthDay> {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM");

    @Override
    public MonthDay convert(String source) {
        return MonthDay.from(FORMATTER.parse(source));
    }
}