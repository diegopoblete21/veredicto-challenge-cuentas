package com.challenge.cuentas.infrastructure.client;

import com.challenge.cuentas.application.ports.output.FeriadosPort;
import com.challenge.cuentas.domain.exception.ServicioException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class BoostrFeriadosAdapter implements FeriadosPort {

    private static final Logger log = LoggerFactory.getLogger(BoostrFeriadosAdapter.class);
    private final RestClient restClient;

    public BoostrFeriadosAdapter(
            @Value("${feriados.url}") String url,
            @Value("${feriados.timeout-ms}") long timeoutMs) {

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofMillis(timeoutMs));
        factory.setReadTimeout(Duration.ofMillis(timeoutMs));

        this.restClient = RestClient.builder().baseUrl(url).requestFactory(factory).build();
    }

    @Override
    public Set<LocalDate> obtenerFeriados() {
        try {
            BoostrResponse response = restClient.get().retrieve()
                    .body(BoostrResponse.class);

            if (response == null || response.data() == null) {
                throw new ServicioException("La API de feriados no devolvió datos.");
            }
            return response.data().stream().map(feriado -> LocalDate.parse(feriado.date()))
                    .collect(Collectors.toSet());

        } catch (RestClientException e) {
            log.error("Falló la comunicación HTTP con la API de Feriados", e);
            throw new ServicioException("Error al comunicarse con el servicio de feriados.", e);
        }
    }

    private record BoostrResponse(String status, List<FeriadoData> data) {}
    private record FeriadoData(String date, String title, String type, boolean inalienable) {}
}
