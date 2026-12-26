package com.revlimit.dto;

import com.revlimit.entity.Vehicle;

public record VehicleResponse (Long id, String marca, String modelo, Integer ano, Integer potenciaCv, Integer cilindradaCc, String combustivel, String motor, Integer injectorQuantity){
    public static VehicleResponse from (Vehicle v){ //Crie um metodo publico e estatico chamado from, que recebe um objeto Vehicle e devolve um objeto VehicleResponse
        return new VehicleResponse(
                v.getId(),
                v.getMarca(),
                v.getModelo(),
                v.getAno(),
                v.getPotenciaCv(),
                v.getCilindradaCc(),
                v.getCombustivel(),
                v.getMotor(),
                v.getInjectorQuantity()
        );
    }
}
