package com.revlimit.dto;

public record PowerEstimateResponse (
        Double potenciaEstimadaCv,
        Double vazaoTotalLbHr,
        String observacao
){}
//É uma estrutura para entregar o resultado do cálculo para o usuario.