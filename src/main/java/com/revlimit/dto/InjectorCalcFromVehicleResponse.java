package com.revlimit.dto;

public record InjectorCalcFromVehicleResponse(
        VehicleResponse veiculo,
        InjectorCalcResponse calculo
) {}


//Aqui, estou guardando as informações que foram passadas, como os dados do veículo e os cálculos.