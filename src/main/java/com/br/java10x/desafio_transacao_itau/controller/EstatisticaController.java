package com.br.java10x.desafio_transacao_itau.controller;

import com.br.java10x.desafio_transacao_itau.docs.EstatisticaControllerDoc;
import com.br.java10x.desafio_transacao_itau.dto.EstatisticaDto;
import com.br.java10x.desafio_transacao_itau.service.TransacaoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/estatistica")
@RequiredArgsConstructor

public class EstatisticaController implements EstatisticaControllerDoc {

    private final TransacaoService transacaoService;

    @GetMapping
    public ResponseEntity<EstatisticaDto> buscarEstatisticas() {
        EstatisticaDto estatisticaDto = transacaoService.buscarEstatisticas();

        log.info("Calculando estatisticas de transações: {}", estatisticaDto);
        return ResponseEntity.ok(estatisticaDto);
    }
}
