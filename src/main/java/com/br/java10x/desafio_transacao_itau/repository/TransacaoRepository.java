package com.br.java10x.desafio_transacao_itau.repository;

import com.br.java10x.desafio_transacao_itau.request.TransacaoRequest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {

    List<TransacaoRequest> listaDeTransacoes = new ArrayList<>();

    public void salvarDados(TransacaoRequest transacaoRequest) {
        listaDeTransacoes.add(transacaoRequest);
    }

    public void deletarDados() {
        listaDeTransacoes.clear();
    }

    public List<TransacaoRequest> buscarTodas() {
        return listaDeTransacoes;
    }
}
