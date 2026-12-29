package com.revlimit.service;

import com.revlimit.dto.PowerEstimateRequest;
import com.revlimit.dto.PowerEstimateResponse;
import com.revlimit.enums.EngineType;
import com.revlimit.enums.FuelType;
import org.springframework.stereotype.Service;

@Service
public class PowerEstimateService {

    private static final double CCMIN_TO_LBHR = 1.0 / 10.5;
    private static final double DUTY_CYCLE = 0.80;
    private static final double FATOR_CABECOTE = 1.10;

    public PowerEstimateResponse estimar (PowerEstimateRequest request){
        double vazaoLbHrPorBico = request.vazaoCcMin() * CCMIN_TO_LBHR;
        double vazaoTotalLbHr = vazaoLbHrPorBico * request.quantidadeBicos();

        double bsfc = obterBsfc(request.tipoMotor(), request.tipoCombustivel());
        double potencia = (vazaoTotalLbHr * DUTY_CYCLE) / bsfc;

        if(Boolean.TRUE.equals(request.cabecotePreparado())){
            potencia *= FATOR_CABECOTE;
        }
        return new PowerEstimateResponse(
                arrendondar(potencia),
                arrendondar(vazaoTotalLbHr),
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

    private double arrendondar(double valor){
        return Math.round(valor * 100.0) / 100.0; //Esse Math.round ele arrendonda um double ou float para o inteiro mais proximo.
    }

}
