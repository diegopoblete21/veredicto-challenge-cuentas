package com.challenge.cuentas.infrastructure.rest;

import com.challenge.cuentas.application.ports.input.ConsultarCuentaUseCase;
import com.challenge.cuentas.application.service.ConsultarSaldoUfService;
import com.challenge.cuentas.domain.model.Cuenta;
import com.challenge.cuentas.domain.model.NumeroCuenta;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Adapter de entrada REST. Traduce HTTP a/desde el caso de uso.
 * No conoce el repositorio ni la fuente de datos.
 */
@RestController
@RequestMapping("/api/v1/cuentas")
public class CuentaController {

    private final ConsultarCuentaUseCase consultarCuenta;
    private final ConsultarSaldoUfService consultarSaldoUfService; 

    public CuentaController(ConsultarCuentaUseCase consultarCuenta, ConsultarSaldoUfService consultarSaldoUfService) { // <-- ¡Agrega el parámetro!
        this.consultarCuenta = consultarCuenta;
        this.consultarSaldoUfService = consultarSaldoUfService;
    }

    @GetMapping("/{numero}")
    public ResponseEntity<CuentaResponse> consultar(@PathVariable String numero) {
        Cuenta cuenta = consultarCuenta.consultar(new NumeroCuenta(numero));
        return ResponseEntity.ok(CuentaResponse.from(cuenta));
    }

    @GetMapping
    public ResponseEntity<List<CuentaResponse>> consultarEstado(@RequestParam String estado){
       List <Cuenta> cuentas = consultarCuenta.consultarPorEstado(estado);
       List <CuentaResponse> response = cuentas.stream().map(CuentaResponse::from).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{numero}/saldo-uf")
    public ResponseEntity<ConsultarSaldoUfService.SaldoUfResponse> consultarSaldoEnUf(
            @PathVariable String numero) {
        
        ConsultarSaldoUfService.SaldoUfResponse response = consultarSaldoUfService.calcularSaldoUf(numero);
        return ResponseEntity.ok(response);
    }
}
