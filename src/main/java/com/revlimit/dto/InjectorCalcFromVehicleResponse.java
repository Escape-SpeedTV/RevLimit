package com.revlimit.dto;

public record InjectorCalcFromVehicleResponse(
        VehicleResponse veiculo,
        InjectorCalcResponse calculo
) {}