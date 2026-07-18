package com.tcs.challenge.client.integration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ClientIntegrationTest {

    @LocalServerPort
    private int port;

    private final HttpClient httpClient = HttpClient.newHttpClient();

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    @Test
    void shouldCreateAndRetrieveClient() throws Exception {
        String requestBody = """
                {
                    "name": "Jose Lema",
                    "gender": "MALE",
                    "age": 30,
                    "identification": "1234567890",
                    "address": "Otavalo sn y principal",
                    "phone": "098254785",
                    "password": "1234",
                    "status": true
                }
                """;

        HttpRequest createRequest = HttpRequest.newBuilder()
                .uri(URI.create(url("/api/clientes")))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> createResponse = httpClient.send(createRequest, HttpResponse.BodyHandlers.ofString());
        assertEquals(201, createResponse.statusCode());

        Matcher matcher = Pattern.compile("\"clientId\"\\s*:\\s*\"([^\"]+)\"").matcher(createResponse.body());
        assertTrue(matcher.find());
        String generatedClientId = matcher.group(1);
        assertTrue(generatedClientId.startsWith("CLI-"));

        HttpRequest getRequest = HttpRequest.newBuilder()
                .uri(URI.create(url("/api/clientes/" + generatedClientId)))
                .GET()
                .build();

        HttpResponse<String> getResponse = httpClient.send(getRequest, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, getResponse.statusCode());
        assertTrue(getResponse.body().contains("Jose Lema"));
    }

    @Test
    void shouldReturn409WhenCreatingDuplicateClient() throws Exception {
        String requestBody = """
                {
                    "name": "Test Duplicate",
                    "gender": "MALE",
                    "age": 25,
                    "identification": "9999999999",
                    "address": "Test",
                    "phone": "0000000000",
                    "password": "1234",
                    "status": true
                }
                """;

        HttpRequest firstRequest = HttpRequest.newBuilder()
                .uri(URI.create(url("/api/clientes")))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        httpClient.send(firstRequest, HttpResponse.BodyHandlers.ofString());

        HttpRequest duplicateRequest = HttpRequest.newBuilder()
                .uri(URI.create(url("/api/clientes")))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> duplicateResponse = httpClient.send(duplicateRequest, HttpResponse.BodyHandlers.ofString());
        assertEquals(409, duplicateResponse.statusCode());
        assertTrue(duplicateResponse.body().contains("DUPLICATE_RESOURCE"));
    }

}
