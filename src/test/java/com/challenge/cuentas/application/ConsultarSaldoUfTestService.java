package com.challenge.cuentas.application;

import com.challenge.cuentas.application.ports.input.ConsultarCuentaUseCase;
import com.challenge.cuentas.application.ports.output.ValorUfPort;
import com.challenge.cuentas.application.service.ConsultarSaldoUfService;
import com.challenge.cuentas.domain.model.Cuenta;
import com.challenge.cuentas.domain.model.NumeroCuenta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ConsultarSaldoUfServiceTest {

    @Test
    @DisplayName("devuelve el saldo convertido a UF.")
    void devuelveSaldoConvertidoAUf() {
        Cuenta cuenta = new Cuenta(new NumeroCuenta("123456"), "Test",
                new BigDecimal("75000"), BigDecimal.ZERO, Cuenta.Estado.ACTIVA, LocalDate.now());

        ConsultarCuentaUseCase consultarCuentaUseCase = mock(ConsultarCuentaUseCase.class);
        ValorUfPort valorUfPort = mock(ValorUfPort.class);

        when(consultarCuentaUseCase.consultar(any(NumeroCuenta.class))).thenReturn(cuenta);
        when(valorUfPort.obtenerValorUf()).thenReturn(new BigDecimal("37500"));

        ConsultarSaldoUfService service = new ConsultarSaldoUfService(consultarCuentaUseCase, valorUfPort);

        ConsultarSaldoUfService.SaldoUfResponse resultado = service.calcularSaldoUf("123456");

        assertNotNull(resultado);
        assertEquals("123456", resultado.numero());
        assertEquals(new BigDecimal("75000"), resultado.saldoDisponible());
        assertEquals(new BigDecimal("37500"), resultado.uf());
        assertEquals(new BigDecimal("2.00"), resultado.saldoEnUf());
    }
}