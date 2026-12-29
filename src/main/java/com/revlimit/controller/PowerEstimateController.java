package com.revlimit.controller;

import com.revlimit.dto.PowerEstimateRequest;
import com.revlimit.dto.PowerEstimateResponse;
import com.revlimit.service.PowerEstimateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/power")
public class PowerEstimateController {

    private final PowerEstimateService service; //O controller recebe as requisições HTTP, mas quem executa a lógica de negócio é o Service. Logo ele precisa ter acesso ao Service para conseguir chamar seus métodos.

    public PowerEstimateController(PowerEstimateService service){
        this.service = service;
    }

    @PostMapping("/estimate")
    public PowerEstimateResponse estimar(@Valid @RequestBody PowerEstimateRequest request){
        return service.estimar(request);
    }
}
