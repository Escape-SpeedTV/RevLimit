package com.revlimit.dto;

import com.revlimit.enums.EngineType;
import com.revlimit.enums.FuelType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record InjectorCalcRequest (
    @NotNull(message = "A potência é obrigatória")
    @Positive(message = "A potência deve ser maior que zero")
    Double potencia,

    @NotNull(message = "A quantidade de bicos é obrigatoria")
    @Min(value = 1, message = "Deve haver pelo menos 1 bico")
    @Max(value = 16, message = "Máximo de 16 bicos")
    Integer quantidadeBicos,

    @NotNull(message = "O tipo de motor é obrigatório")
    EngineType tipoMotor,

    @NotNull(message = "O tipo de combustível é obrigatório")
    FuelType tipoCombustivel,

    @NotNull(message = "O ciclo de trabalho é obrigatório")
    @Min(value = 1, message = "Ciclo de trabalho deve ser entre 1 e 100")
    @Max(value = 100, message = "Ciclo de trabalho deve ser entre 1 e 100")
    Integer cicloTrabalho
    ){}
