package com.challenge.cuentas.application.service;

import com.challenge.cuentas.application.ports.input.ConsultarCuentaUseCase;
import com.challenge.cuentas.application.ports.output.ValorUfPort;
import com.challenge.cuentas.domain.model.Cuenta;
import com.challenge.cuentas.domain.model.NumeroCuenta;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ConsultarSaldoUfService {

    private final ConsultarCuentaUseCase consultarCuentaUseCase;
    private final ValorUfPort valorUfPort;

    public ConsultarSaldoUfService(ConsultarCuentaUseCase consultarCuentaUseCase,  ValorUfPort valorUfPort) {
        this.consultarCuentaUseCase = consultarCuentaUseCase;
        this.valorUfPort = valorUfPort;
    }

    public SaldoUfResponse calcularSaldoUf(String numeroCuenta) {
        Cuenta cuenta = consultarCuentaUseCase.consultar(new NumeroCuenta(numeroCuenta));

        BigDecimal valorUf = valorUfPort.obtenerValorUf();

        BigDecimal saldoEnUf = cuenta.saldoDisponible().divide(valorUf, 2, RoundingMode.HALF_UP);

        return new SaldoUfResponse(
                cuenta.numero().valor(), 
                cuenta.saldoDisponible(), 
                valorUf, 
                saldoEnUf
        );
    }

    public record SaldoUfResponse(
            String numero,
            BigDecimal saldoDisponible,
            BigDecimal uf,
            BigDecimal saldoEnUf
    ) {}
}
