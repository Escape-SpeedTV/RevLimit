package com.revlimit.controller;

import com.revlimit.dto.ConvertRequest;
import com.revlimit.dto.ConvertResponse;
import com.revlimit.service.ConverterService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/convert") //Aqui eu estou definindo o caminho base desse Controller. No caso, minha rota ficaria "http://localhost:8080/api/convert"
public class ConverterController {

    private final ConverterService converterService; //Aqui eu estou declarando um atributo do tipo ConverterService.

    public ConverterController(ConverterService converterService){
        this.converterService = converterService;
    }

    @PostMapping
    public ConvertResponse converter(@Valid @RequestBody ConvertRequest request){
        return converterService.converter(request);
    }
}
