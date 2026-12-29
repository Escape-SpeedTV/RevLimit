package com.revlimit.dto;

import com.revlimit.enums.FuelType;
import com.revlimit.enums.EngineType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PowerEstimateRequest (
        @NotNull(message = "A quantidade de bicos é obrigatoria")
        @Min(value = 1, message = "Deve haver pelo menos 1 bico injetor!")
        @Max(value = 16, message = "Máximo de 16 bicos injetores")
        Integer quantidadeBicos,

        @NotNull(message = "A vazão dos bicos injetores é obrigatória")
        @Positive(message = "A vazão deve ser maior que zero")
        Double vazaoCcMin,

        @NotNull(message = "O tipo de motor é obrigatório!")
        EngineType tipoMotor,

        @NotNull(message = "O tipo de combustível é obrigatório!")
        FuelType tipoCombustivel,

        Double pressaoTurboBar,
        Integer cilindradaCc,
        Boolean cabecotePreparado
){}
