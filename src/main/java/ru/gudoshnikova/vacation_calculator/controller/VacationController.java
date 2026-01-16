package ru.gudoshnikova.vacation_calculator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateRequestDto;
import ru.gudoshnikova.vacation_calculator.dto.VacationCalculateResponseDto;
import ru.gudoshnikova.vacation_calculator.service.VacationPayService;

import javax.validation.Valid;

/**
 * REST-контроллер для расчёта отпускных выплат.
 */
@RestController
@RequestMapping("/calculate")
public class VacationController {

    private final VacationPayService vacationPayService;

    @Autowired
    public VacationController(VacationPayService vacationPayService) {
        this.vacationPayService = vacationPayService;
    }

    /**
     * Рассчитывает сумму отпускных на основе переданных параметров.
     *
     * @param request параметры расчёта отпускных
     * @return сумма отпускных
     */
    @GetMapping
    public VacationCalculateResponseDto calculate(@Valid VacationCalculateRequestDto request) {
        return vacationPayService.calculate(request);
    }
}