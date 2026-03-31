package com.melo.desafio_itau.services;

import java.util.DoubleSummaryStatistics;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.melo.desafio_itau.models.EstatisticasDTO;
import com.melo.desafio_itau.models.TransacaoDTO;

@Service
public class EstatisticasService {

    @Autowired
    private TransacaoService transacaoService;

    public EstatisticasDTO getEstatisticas() {
        List<TransacaoDTO> transacoes = transacaoService.getTransacoes(60);
        EstatisticasDTO dto;

        if (transacoes.isEmpty()) {
            dto = new EstatisticasDTO(
                    0L,
                    0.00,
                    0.00,
                    0.00,
                    0.00
                );
        } else {
            DoubleSummaryStatistics statistics = new DoubleSummaryStatistics();
            
            for (TransacaoDTO t : transacoes) {
                statistics.accept(t.valor().doubleValue());
            }
            
            dto = new EstatisticasDTO(
                statistics.getCount(),
                statistics.getSum(), 
                statistics.getAverage(), 
                statistics.getMin(), 
                statistics.getMax()
            );   
        }
        return dto;
    }
}
