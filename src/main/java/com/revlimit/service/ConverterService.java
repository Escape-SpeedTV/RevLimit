package com.revlimit.service;

import com.revlimit.dto.ConvertRequest;
import com.revlimit.dto.ConvertResponse;
import org.springframework.stereotype.Service;

@Service
public class ConverterService {

    private static final double LBHR_TO_CCMIN = 10.5;
    private static final double PSI_TO_BAR = 0.0689476;

    public ConvertResponse converter(ConvertRequest request){
        String tipo = request.tipo().toUpperCase();
        double valor = request.valor();

        return switch (tipo){
            case "LBHR_CCMIN" -> new ConvertResponse(
                    tipo, valor, valor * LBHR_TO_CCMIN, "lb/hr", "cc/min");
            case "CCMIN_LBHR" -> new ConvertResponse(
                    tipo, valor, valor / LBHR_TO_CCMIN, "cc/min", "lb/hr");
            case "PSI_BAR" -> new ConvertResponse(
                    tipo, valor, valor * PSI_TO_BAR, "psi", "bar");
            case "BAR_PSI" -> new ConvertResponse(
                    tipo, valor, valor / PSI_TO_BAR, "bar", "psi");
            case "HP_WHP" -> {
                double fator = obterFatorTransmissao(request.transmissao());
                yield new ConvertResponse(tipo, valor, valor * fator, "hp", "whp");
            }
            case "WHP_HP" -> {
                double fator = obterFatorTransmissao(request.transmissao());
                yield new ConvertResponse(
                        tipo, valor, valor / fator, "whp", "hp");
            }

            default -> throw new IllegalArgumentException(
                    "Tipo de conversão inválido: " + tipo + ". Use: LBHR_CCMIN, CCMIN_LBHR, PSI_BAR, BAR_PSI, HP_WHP, WHP_HP");
        };
    }

    private double obterFatorTransmissao(String transmissao){
        if(transmissao == null || transmissao.isBlank()){
            return 0.85; //Padrão câmbio manual (15% de perda).
        }

        return switch (transmissao.toLowerCase()){
            case "MANUAL" -> 0.85;
            case "AUTOMATICO" -> 0.80;
            case "AWD" -> 0.75;
            default -> throw new IllegalArgumentException(
                    "Transmissao inválida: " + transmissao + ". Use: MANUAL, AUTOMATICO ou AWD");
        };
    }
}
