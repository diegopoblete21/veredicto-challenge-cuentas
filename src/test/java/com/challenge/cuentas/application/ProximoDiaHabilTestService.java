package com.challenge.cuentas.application;

import com.challenge.cuentas.application.ports.output.FeriadosPort;
import com.challenge.cuentas.application.service.ProximoDiaHabilService;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ProximoDiaHabilTestService {

    @Test
    @DisplayName("devuelve el proximo dia habil saltando los feriados y fines de semana")
      void calculaProximoDiaHabilSaltandoFeriados() {
      LocalDate hoy = LocalDate.now();
      LocalDate manana = hoy.plusDays(1);
      LocalDate pasadoManana = hoy.plusDays(2);

      FeriadosPort feriadosPort = mock(FeriadosPort.class);
      when(feriadosPort.obtenerFeriados()).thenReturn(Set.of(manana, pasadoManana));

      ProximoDiaHabilService service = new ProximoDiaHabilService(feriadosPort);

      ProximoDiaHabilService.ProximoDiaResponse resultado = service.calcular();

      assertNotNull(resultado);
      assertNotNull(resultado.fecha());
      assertTrue(resultado.fecha().isAfter(pasadoManana));
    }
}
