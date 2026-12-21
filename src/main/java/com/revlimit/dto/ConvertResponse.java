package com.revlimit.dto;

public record ConvertResponse (
    String tipo,
    Double valorEntrada,
    Double valorConvertido,
    String unidadeEntrada,
    String unidadeSaida
){};
