package com.revlimit.dto;

public record ConvertResponse (
    String tipo,
    Double valorEntrada,
    Double valorConvertido,
    String unidadeEntrada,
    String unidadeSaida
){};

//Nesse trecho, eu estou devolvendo o que foi recebido.
//ConvertRequest: representa o que chega.
//ConvertResponse: representa o que sai.