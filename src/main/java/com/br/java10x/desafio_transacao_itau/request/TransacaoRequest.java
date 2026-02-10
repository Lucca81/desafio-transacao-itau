package com.br.java10x.desafio_transacao_itau.request;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Validated
public record TransacaoRequest(

        @NotNull(message="O valor da transação é obrigatorio")
        @Positive(message = "O valor da transação de ser igual ou maior a zero")
        BigDecimal valor,
        @NotNull(message = "Data e hora são obrigatorias")
        OffsetDateTime dataHora

) {
}
