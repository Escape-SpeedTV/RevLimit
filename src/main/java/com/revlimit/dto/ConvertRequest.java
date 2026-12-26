package com.revlimit.dto; //Data Transfer Object (DTO)

import jakarta.validation.constraints.NotBlank; //A biblioteca NotBlank, ela serve para que o usuario digite ao menos um caractere, e que não seja um espaço em branco.
import jakarta.validation.constraints.NotNull; //Essa biblioteca exige que algum valor seja informado, pode ser 0.0 ou 1.1... mas não pode valor nulo ou espaço.
import jakarta.validation.constraints.Positive; //Essa biblioteca, exige que o usuário digite um valor positivo! E claro, impede que o usuário digite um espaço em branco.

public record ConvertRequest ( //O record, simplifica a criação de classes cuja principal responsabilidade é representar e transportar dados, evitando código repetitivo. E utilizamos ele, quando não precisamos alterar algo, um exemplo, alterar alguma informação.S
    @NotBlank(message = "O tipo de conversão é obrigatório") String tipo, //Se o usuário digitar espaço, ou nada, ele da essa mensagem.
    @NotNull(message = "O valor é obrigatório") //Se o usuário não digitar nada, ou apenas dar um espaço, esse texto é exibido
    @Positive(message = "O valor deve ser maior que zero") Double valor, //Se o usuário digitar um valor negativo, essa mensagem será informada.
    String transmissao
){}
