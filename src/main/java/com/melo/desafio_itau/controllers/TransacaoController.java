package com.melo.desafio_itau.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.melo.desafio_itau.exceptions.AfterNowException;
import com.melo.desafio_itau.exceptions.InvalidRequestBodyException;
import com.melo.desafio_itau.exceptions.NegativeValueException;
import com.melo.desafio_itau.models.TransacaoDTO;
import com.melo.desafio_itau.services.TransacaoService;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity<Void> adicionaTransacao(@RequestBody TransacaoDTO body) {
        ResponseEntity<Void> response;

        try {
            transacaoService.adicionaTransacao(body);
            response = ResponseEntity.status(201).build();
        } catch (AfterNowException | NegativeValueException e) {
            response = ResponseEntity.unprocessableContent().build();
        } catch (InvalidRequestBodyException e) {
            response = ResponseEntity.badRequest().build();
        }
        
        return response;
    }

    @GetMapping
    public ResponseEntity<Void> removerTudo() {
        transacaoService.removeTransacoes();
        return ResponseEntity.ok().build();
    }
    
    
}
