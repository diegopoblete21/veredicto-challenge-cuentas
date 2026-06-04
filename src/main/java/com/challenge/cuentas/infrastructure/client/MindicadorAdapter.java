package com.challenge.cuentas.infrastructure.client;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.challenge.cuentas.application.ports.output.ValorUfPort;
import com.challenge.cuentas.domain.exception.ServicioException;

@Component
public class MindicadorAdapter implements ValorUfPort{
    
    private final RestClient restClient;

    private static final Logger log = LoggerFactory.getLogger(MindicadorAdapter.class);

    public MindicadorAdapter(
            @Value("${indicadores.uf-url}") String url,
            @Value("${indicadores.timeout-ms}") long timeoutMs) { 

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofMillis(timeoutMs)); 
        factory.setReadTimeout(Duration.ofMillis(timeoutMs));    
        this.restClient = RestClient.builder().baseUrl(url).requestFactory(factory).build();
    }

    @Override
    public BigDecimal obtenerValorUf(){
        try {
            MindicadorResponse response = restClient.get()
                    .retrieve().body(MindicadorResponse.class);

            if (response == null || response.serie().isEmpty()) {
                throw new ServicioException("La API de mindicador no devolvió valores.");
            }
            return response.serie().get(0).valor();

        } catch (RestClientException e) { 
            
            log.error("Falló la comunicación HTTP con la API de mindicador", e);
            
            throw new ServicioException("Error al comunicarse con el servicio.", e);
        }
    }

    private record MindicadorResponse(List<Serie> serie) {}
    private record Serie(BigDecimal valor) {}
}
