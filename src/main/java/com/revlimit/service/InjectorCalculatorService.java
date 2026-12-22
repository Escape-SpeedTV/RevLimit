package com.revlimit.service;

import com.revlimit.dto.InjectorCalcRequest;
import com.revlimit.dto.InjectorCalcResponse;
import com.revlimit.enums.EngineType;
import com.revlimit.enums.FuelType;
import org.springframework.stereotype.Service;

@Service
public class InjectorCalculatorService {

    private static final double LBHR_TO_CCMIN = 10.5;

    public InjectorCalcResponse calcular(InjectorCalcRequest request){
        double bsfc = obterBsfc(request.tipoMotor(), request.tipoCombustivel());
        double dutyCycle = request.cicloTrabalho() / 100.0;

        double vazaoLbhr = (request.potencia() * bsfc) / (request.quantidadeBicos() * dutyCycle);

        double vazaoCcMin = vazaoLbhr * LBHR_TO_CCMIN;

        return new InjectorCalcResponse(
                arrendodar(vazaoLbhr),
                arrendodar(vazaoCcMin),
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

    private double arrendodar(double valor){
        return Math.round(valor * 100.0) / 100.0;
    }
}
