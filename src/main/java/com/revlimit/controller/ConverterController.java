package com.revlimit.controller;

import com.revlimit.dto.ConvertRequest; //Aqui, estou recebendo os dados enviado pelo o cliente.
import com.revlimit.dto.ConvertResponse; //Aqui, estou devolvendo o objeto ao cliente.
import com.revlimit.service.ConverterService; //Esse trecho, ele é o responsável pela a lógica da conversão!
import jakarta.validation.Valid; //Aqui, é uma biblioteca que pede os dados recebidos e valida, antes de ser processado.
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
