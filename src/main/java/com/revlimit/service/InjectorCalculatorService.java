package com.revlimit.service;

import com.revlimit.dto.*;
import com.revlimit.entity.Vehicle;
import com.revlimit.repository.VehicleRepository;
import com.revlimit.enums.EngineType;
import com.revlimit.enums.FuelType;
import org.springframework.stereotype.Service;

@Service
public class InjectorCalculatorService {

    private static final double LBHR_TO_CCMIN = 10.5;

    private final VehicleRepository vehicleRepository;

    public InjectorCalculatorService(VehicleRepository vehicleRepository){
        this.vehicleRepository = vehicleRepository;
    }

    public InjectorCalcResponse calcular(InjectorCalcRequest request){
        return calcularInterno(
                request.potencia(),
                request.quantidadeBicos(),
                request.tipoMotor(),
                request.tipoCombustivel(),
                request.cicloTrabalho()
        );

    }

    public InjectorCalcFromVehicleResponse calcularPorVeiculo(InjectorCalcFromVehicleRequest request){
        Vehicle veiculo = vehicleRepository.findById(request.vehicleId()).orElseThrow(() -> new IllegalArgumentException("Veiculo não encontrado com ID: " + request.vehicleId()));

        InjectorCalcResponse calculo = calcularInterno(
                veiculo.getPotenciaCv().doubleValue(),
                veiculo.getInjectorQuantity(),
                request.tipoMotor(),
                request.tipoCombustivel(),
                request.cicloTrabalho()
        );

        return new InjectorCalcFromVehicleResponse(VehicleResponse.from(veiculo), calculo);
    }

    private InjectorCalcResponse calcularInterno(Double potencia, Integer quantidadeBicos, EngineType tipoMotor, FuelType tipoCombustivel, Integer cicloTrabalhado){
        double bsfc = obterBsfc(tipoMotor, tipoCombustivel);
        double dutyCycle = cicloTrabalhado / 100.0;

        double vazaoLbHr = (potencia * bsfc) / (quantidadeBicos * dutyCycle);
        double vazaoCcMin = vazaoLbHr * LBHR_TO_CCMIN;

        return new InjectorCalcResponse(
                arredondar(vazaoLbHr),
                arredondar(vazaoCcMin),
                "Resultado estimado. Não substitui teste em dinamômetro."
        );
    }


    private double obterBsfc(EngineType motor, FuelType combustivel){
        return switch (motor){
            case ASPIRADO -> switch (combustivel) {
                case GASOLINA -> 0.50;
                case ETANOL -> 0.65;
                case METANOL -> 0.85;
            };
            case TURBO -> switch (combustivel) {
                case GASOLINA -> 0.60;
                case ETANOL -> 0.78;
                case METANOL -> 1.00;
            };
            case SUPERCHARGED -> switch (combustivel) {
                case GASOLINA -> 0.65;
                case ETANOL -> 0.85;
                case METANOL -> 1.10;
            };
        };
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
