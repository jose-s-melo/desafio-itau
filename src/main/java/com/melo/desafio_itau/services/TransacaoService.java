package com.melo.desafio_itau.services;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.melo.desafio_itau.models.Transacao;
import com.melo.desafio_itau.models.TransacaoDTO;

@Service
public class TransacaoService {

    private final List<Transacao> transacoes = new LinkedList<>();

    public void adicionaTransacao(TransacaoDTO dto) {
        if (dto != null) {
            if (dto.valor().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException();
            }

            if (dto.dataHora().isAfter(Instant.now())) {
                throw new IllegalArgumentException();
            }

            Transacao transacao = new Transacao(dto.valor(), dto.dataHora());

            this.transacoes.add(transacao);
        }
    }

    public void removeTransacoes() {
        this.transacoes.clear();
    }

}
