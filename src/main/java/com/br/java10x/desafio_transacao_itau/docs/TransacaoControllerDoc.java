package com.br.java10x.desafio_transacao_itau.docs;

import com.br.java10x.desafio_transacao_itau.request.TransacaoRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Transações", description = "Endpoints responsaveis por criar e adicionar as transações em uma lista assim como limpala")
public interface TransacaoControllerDoc {

    @Operation(summary = "Cria transação",
            description = "Recebe uma transação valida e adiciona em uma lista")
    @ApiResponse(
            responseCode ="201",
            description = "Transação criada com sucesso")
    @ApiResponse(
            responseCode ="422",
            description = "Erro de validação capturado")
    @ApiResponse(
            responseCode ="400",
            description = "Erro inesperado no servidor")

    ResponseEntity<Void> adicionar(@RequestBody TransacaoRequest transacaoRequest);

    @Operation(summary = "Deleta transação",
            description = "Remove todas as transaçoes adicionais na lista")
    @ApiResponse(
            responseCode ="201",
            description = "Transação criada com sucesso")
    ResponseEntity<Void> deletar();

}
