package com.firma.firma.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.firma.firma.services.FirmaFuncionarioService;

@RestController
@RequestMapping("/firma")
public class FirmaController {

    private final FirmaFuncionarioService firmaFuncionarioService;

    public FirmaController(FirmaFuncionarioService firmaFuncionarioService) {
        this.firmaFuncionarioService = firmaFuncionarioService;
    }

    @GetMapping("/{rut}")
    public ResponseEntity<Object> getFirmaFuncionario(@PathVariable Integer rut) {

        return ResponseEntity.ok(firmaFuncionarioService.getFirmaFuncionario(rut));

    }

}
