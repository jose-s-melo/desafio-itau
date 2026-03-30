package com.melo.desafio_itau.services;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.melo.desafio_itau.exceptions.AfterNowException;
import com.melo.desafio_itau.exceptions.InvalidRequestBodyException;
import com.melo.desafio_itau.exceptions.NegativeValueException;
import com.melo.desafio_itau.models.Transacao;
import com.melo.desafio_itau.models.TransacaoDTO;

@Service
public class TransacaoService {

    private final List<Transacao> transacoes = new LinkedList<>();

    public void adicionaTransacao(TransacaoDTO dto) {
        if (dto != null) {
            if (dto.valor().compareTo(BigDecimal.ZERO) < 0) {
                throw new NegativeValueException();
            }

            if (dto.dataHora().isAfter(Instant.now())) {
                throw new AfterNowException();
            }

            Transacao transacao = new Transacao(dto.valor(), dto.dataHora());

            this.transacoes.add(transacao);
        } else {
            throw new InvalidRequestBodyException();
        }
    }

    public void removeTransacoes() {
        this.transacoes.clear();
    }

    public List<TransacaoDTO> getTransacoes(long seconds) {
        Instant now = Instant.now();
        Instant required = now.minus(seconds, ChronoUnit.SECONDS);
        List<TransacaoDTO> returnList = new LinkedList<>();

        for (Transacao t : transacoes) {
            if (t.getDataHora().isBefore(now) && !t.getDataHora().isBefore(required)) {
                returnList.add(
                        new TransacaoDTO(
                            t.getValor(), 
                            t.getDataHora()
                                .atOffset(ZoneOffset.ofHours(-3))
                                .toInstant()
                        )
                );
            }
        }

        return returnList;
    }

}
