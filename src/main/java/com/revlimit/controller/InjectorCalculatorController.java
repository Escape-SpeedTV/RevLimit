package com.revlimit.controller;

import com.revlimit.dto.*;
import com.revlimit.service.InjectorCalculatorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/injectors")
public class InjectorCalculatorController {

    private final InjectorCalculatorService service;

    public InjectorCalculatorController(InjectorCalculatorService service){
        this.service = service;
    }

    @PostMapping("/calculate")
    public InjectorCalcResponse calcular(@Valid @RequestBody InjectorCalcRequest request){
        return service.calcular(request);
    }

    @PostMapping("/calculate-from-vehicle")
    public InjectorCalcFromVehicleResponse calcularPorVeiculo(
            @Valid @RequestBody InjectorCalcFromVehicleRequest request){
        return service.calcularPorVeiculo(request);
    }
}
