package com.br.java10x.desafio_transacao_itau.controller;

import com.br.java10x.desafio_transacao_itau.docs.TransacaoControllerDoc;
import com.br.java10x.desafio_transacao_itau.repository.TransacaoRepository;
import com.br.java10x.desafio_transacao_itau.request.TransacaoRequest;
import com.br.java10x.desafio_transacao_itau.service.TransacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@RequestMapping("/transacao")
@RequiredArgsConstructor

public class TransacaoController implements TransacaoControllerDoc {

    private final TransacaoService transacaoService;
    private final TransacaoRepository transacaoRepository;

    @PostMapping

    public ResponseEntity adicionar(@RequestBody TransacaoRequest transacaoRequest) {
        try {
            transacaoService.validarTransacao(transacaoRequest);
            transacaoRepository.salvarDados(transacaoRequest);
            return ResponseEntity.status(HttpStatus.CREATED).build();

        } catch (IllegalArgumentException exception) {
            log.error("Erro em uma ou mais validações, tente novamente");
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        } catch (Exception exception) {
            log.error("Erro no servidor, tente novamente");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping
    public ResponseEntity deletar() {
        log.info("Erro no servidor, tente novamente");
        transacaoService.deletar();
        return ResponseEntity.ok().build();

    }

}
