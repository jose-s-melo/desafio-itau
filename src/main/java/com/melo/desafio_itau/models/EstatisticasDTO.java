package com.melo.desafio_itau.models;

public record EstatisticasDTO(
    Long count,
    Double sum,
    Double avg,
    Double min,
    Double max
) {}
