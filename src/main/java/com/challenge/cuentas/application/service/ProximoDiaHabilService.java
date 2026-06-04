package com.challenge.cuentas.application.service;

import com.challenge.cuentas.application.ports.output.FeriadosPort;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

@Service
public class ProximoDiaHabilService {
    private final FeriadosPort feriadosPort;

    public ProximoDiaHabilService(FeriadosPort feriadosPort) {
        this.feriadosPort = feriadosPort;
    }

    public ProximoDiaResponse calcular() {
        Set<LocalDate> feriados = feriadosPort.obtenerFeriados();
        
        LocalDate diaEvaluado = LocalDate.now().plusDays(1);

        while (esFinDeSemana(diaEvaluado) || feriados.contains(diaEvaluado)) {
            diaEvaluado = diaEvaluado.plusDays(1);
        }

        return new ProximoDiaResponse(diaEvaluado);
    }

    private boolean esFinDeSemana(LocalDate fecha) {
        DayOfWeek dia = fecha.getDayOfWeek();
        return dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY;
    }

    public record ProximoDiaResponse(LocalDate fecha) {}
}
