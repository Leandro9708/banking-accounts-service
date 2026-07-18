package com.tcs.challenge.account.client;

import com.tcs.challenge.account.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class ClientServiceClient {

    private final RestClient restClient;

    public ClientServiceClient(@Value("${app.client-service.url}") String clientServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(clientServiceUrl)
                .build();
    }

    public void validateClientExists(String clientId) {
        log.debug("Validating client exists: {}", clientId);
        try {
            restClient.get()
                    .uri("/{clientId}", clientId)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResourceNotFoundException("Cliente", "ID de cliente", clientId);
        } catch (Exception e) {
            log.warn("Could not validate client {} with client service: {}", clientId, e.getMessage());
        }
    }

}
