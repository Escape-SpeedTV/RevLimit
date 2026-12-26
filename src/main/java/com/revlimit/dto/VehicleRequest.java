package com.revlimit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record VehicleRequest (
        @NotBlank(message = "A marca é obrigatória!")
        String marca,

        @NotNull(message = "O modelo é obrigatório!")
        String modelo,

        @NotNull(message = "O ano é obrigatório!")
        @Positive(message = "O ano deve ser positivo!")
        Integer ano,

        @NotNull(message = "A potência é obrigatória")
        @Positive(message = "A potência deve ser maior que zero")
        Integer potenciaCv,

        @NotNull(message = "A cilindrada é obrigatória")
        @Positive(message = "A cilindrada deve ser maior que zero")
        Integer cilindradaCc,

        @NotBlank(message = "O combustível é obrigatório")
        String combustivel,

        String motor,

        @NotNull(message = "A quantidade de bicos é obrigatória")
        @Positive(message = "A quantidade de bicos deve ser maior que zero")
        Integer injectorQuantity
){}
