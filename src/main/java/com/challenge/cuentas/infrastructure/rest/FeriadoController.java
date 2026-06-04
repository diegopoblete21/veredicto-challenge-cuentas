package com.challenge.cuentas.infrastructure.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.challenge.cuentas.application.service.ProximoDiaHabilService;

@RestController
@RequestMapping("/api/v1/feriados")
public class FeriadoController {

    private final ProximoDiaHabilService proximoFeriadoService;

    public FeriadoController(ProximoDiaHabilService proximoFeriadoService) {
        this.proximoFeriadoService = proximoFeriadoService;
    }

    @GetMapping("/proximo")
    public ResponseEntity<ProximoDiaHabilService.ProximoDiaResponse> obtenerProximoDiaHabil() {
        return ResponseEntity.ok(proximoFeriadoService.calcular());
    }
}