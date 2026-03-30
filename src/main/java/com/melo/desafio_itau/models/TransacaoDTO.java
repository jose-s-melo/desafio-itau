package com.melo.desafio_itau.models;

import java.math.BigDecimal;
import java.time.Instant;

public record TransacaoDTO(
    BigDecimal valor,
    Instant dataHora
) {}
