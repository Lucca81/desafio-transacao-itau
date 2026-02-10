package com.br.java10x.desafio_transacao_itau.service;

import com.br.java10x.desafio_transacao_itau.dto.EstatisticaDto;
import com.br.java10x.desafio_transacao_itau.properties.EstatisticaProperties;
import com.br.java10x.desafio_transacao_itau.repository.TransacaoRepository;
import com.br.java10x.desafio_transacao_itau.request.TransacaoRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;
    private final EstatisticaProperties estatisticaProperties;


    public void validarTransacao(TransacaoRequest transacaoRequest) {

        if (transacaoRequest.valor() == null || transacaoRequest.valor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Error: Transação não e valida, transações devem ter valor maior que zero e não pode ser vazio");
        }
        if (transacaoRequest.dataHora() == null || transacaoRequest.dataHora().isAfter(OffsetDateTime.now())) {
            throw new IllegalArgumentException("Error: na data da Transação");
        }
    }

    public void deletar() {
        transacaoRepository.deletarDados();
    }

    public EstatisticaDto buscarEstatisticas() {
        log.info("Recebe o valor (segundos) da classe estatisticaProperties");
        OffsetDateTime intervaloDeTempo = OffsetDateTime.now().minusSeconds(estatisticaProperties.segundos());


        log.info("DoubleSummaryStatistics: facilita os cálculos, .filter: pega apenas se a transação for depois do tempo limite, .mapToDouble converte o BigDecimal em double");
        DoubleSummaryStatistics estatisticas = transacaoRepository.buscarTodas().stream()
                .filter(transacao -> transacao.dataHora().isAfter(intervaloDeTempo))
                .mapToDouble(transacao -> transacao.valor().doubleValue())
                .summaryStatistics();

        log.info("Se não houver nenhuma transação válida nos últimos x segundos, devolve um relatório zerado.");
        if (estatisticas.getCount() == 0) {
            return new EstatisticaDto(0, 0.0, 0.0, 0.0, 0.0);
        }

        log.info("Mostra o resultado dos calculos");
        return new EstatisticaDto(
                estatisticas.getCount(),
                estatisticas.getAverage(),
                estatisticas.getMax(),
                estatisticas.getMin(),
                estatisticas.getSum()
        );
    }
}
