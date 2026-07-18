package com.tcs.challenge.client.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class AccountServiceClient {

    private final RestClient restClient;

    public AccountServiceClient(@Value("${app.account-service.url}") String accountServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(accountServiceUrl)
                .build();
    }

    public boolean hasActiveAccounts(String clientId) {
        log.debug("Checking active accounts for client: {}", clientId);
        try {
            return Boolean.TRUE.equals(
                    restClient.get()
                            .uri("/client/{clientId}/active", clientId)
                            .retrieve()
                            .body(Boolean.class)
            );
        } catch (Exception e) {
            log.warn("Could not check accounts for client {} with account service: {}", clientId, e.getMessage());
            return false;
        }
    }
}
