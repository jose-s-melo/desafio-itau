package com.melo.desafio_itau.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import com.melo.desafio_itau.models.EstatisticasDTO;
import com.melo.desafio_itau.services.EstatisticasService;


@RestController
@RequestMapping("/estatistica")
public class EstatisticasController {

    @Autowired
    private EstatisticasService estatisticasService;

    @GetMapping
    public ResponseEntity<EstatisticasDTO> getEstatisticas() {
        return ResponseEntity.ok(estatisticasService.getEstatisticas());
    }
    
}
