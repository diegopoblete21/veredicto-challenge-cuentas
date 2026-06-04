package com.challenge.cuentas.application.ports.output;

import java.time.LocalDate;
import java.util.Set;

public interface FeriadosPort {
    Set<LocalDate> obtenerFeriados();
}
