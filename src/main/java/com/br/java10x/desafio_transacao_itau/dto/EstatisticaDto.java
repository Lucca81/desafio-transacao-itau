package com.br.java10x.desafio_transacao_itau.dto;


public record EstatisticaDto(
        long count,
        double avg,
        double max,
        double min,
        double sum

) {
}
