package com.br.java10x.desafio_transacao_itau.docs;

import com.br.java10x.desafio_transacao_itau.dto.EstatisticaDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Estatisticas",
description = "Endpoint responsavel por buscar as estatisticas")
public interface EstatisticaControllerDoc {


    @Operation(summary = "Busca estatisticas",
    description = "Busca todas as estatisticas dentro de x segundos" )

    @ApiResponse(responseCode = "201",
    description = "Transação criada com sucesso")
    ResponseEntity<EstatisticaDto>buscarEstatisticas();
}
