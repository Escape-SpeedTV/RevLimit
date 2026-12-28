package com.revlimit.dto;
import com.revlimit.enums.FuelType;
import com.revlimit.enums.EngineType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record InjectorCalcFromVehicleRequest (
        @NotNull(message = "O id do veículo é obrigatório!") Long vehicleId,
        @NotNull(message = "O tipo de motor é obrigatório!")EngineType tipoMotor,
        @NotNull(message = "O tipo de combustível é obrigatório!")FuelType tipoCombustivel,

        @NotNull(message = "O ciclo trabalhado é obrigatório!")
        @Min(value = 1, message = "O ciclo trabalhado deve ser entre 1 e 100")
        @Max(value = 100, message = "O ciclo trabalhado deve ser entre 1 e 100")
        Integer cicloTrabalho
        ){}
