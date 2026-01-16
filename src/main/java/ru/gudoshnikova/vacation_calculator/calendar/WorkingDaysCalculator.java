package ru.gudoshnikova.vacation_calculator.calendar;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.MonthDay;

/**
 * Компонент для расчёта количества рабочих дней в заданном диапазоне дат.
 * Учитывает выходные и праздничные дни.
 */
@Component
@RequiredArgsConstructor
public class WorkingDaysCalculator {

    private final CalendarProperties calendarProperties;

    public int calculate(LocalDate start, LocalDate end) {
        int days = 0;
        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            if (isWorkingDay(date)) {
                days++;
            }
        }
        return days;
    }

    private boolean isWorkingDay(LocalDate date) {
        return !isHoliday(date) && !isWeekend(date);
    }

    private boolean isWeekend(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day.equals(DayOfWeek.SATURDAY) || day.equals(DayOfWeek.SUNDAY);
    }

    private boolean isHoliday(LocalDate date) {
        return calendarProperties.getHolidays().contains(MonthDay.from(date));
    }
}