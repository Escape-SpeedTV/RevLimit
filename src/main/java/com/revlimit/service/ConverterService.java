package com.revlimit.service;

import com.revlimit.dto.ConvertRequest;
import com.revlimit.dto.ConvertResponse;
import org.springframework.stereotype.Service;

@Service // @Service: avisa ao Spring que esta classe guarda as regras de negócio e pode ser injetada em outros lugares, nesse caso o ConverterController vai chamar o ConverterService!
public class ConverterService {

    private static final double LBHR_TO_CCMIN = 10.5;  //Aqui, eu estou usando ele, para converter a vazão de combustível de lb/hr para cc/min.
    private static final double PSI_TO_BAR = 0.0689476; //Por que estou usando constante? Caso eu for usar em algum lugar, eu não preciso escrever o numero várias vezes, basta escrever o nome, é como se fosse uma variável.

    public ConvertResponse converter(ConvertRequest request){ //Aqui foi criado um metodo chamado converter, e ele recebe uma solicitação de conversão e devolve uma resposta de conversão.
        String tipo = request.tipo().toUpperCase(); //Aqui eu estou pegando o que o usuario escreveu, e estou colocando em letra maiuscula.
        double valor = request.valor(); //Se o usuário digitou 100, eu vou converter para double, deixando assim 100.0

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

        return switch (transmissao.toUpperCase()){
            case "MANUAL" -> 0.85;
            case "AUTOMATICO" -> 0.80;
            case "AWD" -> 0.75;
            default -> throw new IllegalArgumentException(
                    "Transmissao inválida: " + transmissao + ". Use: MANUAL, AUTOMATICO ou AWD");
        };
    }
}
