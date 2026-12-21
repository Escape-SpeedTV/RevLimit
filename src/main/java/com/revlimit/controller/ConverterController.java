package com.revlimit.controller;

import com.revlimit.dto.ConvertRequest;
import com.revlimit.dto.ConvertResponse;
import com.revlimit.service.ConverterService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/convert")
public class ConverterController {

    private final ConverterService converterService;

    public ConverterController(ConverterService converterService){
        this.converterService = converterService;
    }

    @PostMapping
    public ConvertResponse converter(@Valid @RequestBody ConvertRequest request){
        return converterService.converter(request);
    }
}
