package com.tcs.challenge.client.service.impl;

import com.tcs.challenge.client.client.AccountServiceClient;
import com.tcs.challenge.client.dto.request.ClientRequestDTO;
import com.tcs.challenge.client.dto.response.ClientResponseDTO;
import com.tcs.challenge.client.event.ClientEventDTO;
import com.tcs.challenge.client.event.ClientEventPublisher;
import com.tcs.challenge.client.exception.ClientHasActiveAccountsException;
import com.tcs.challenge.client.exception.DuplicateResourceException;
import com.tcs.challenge.client.exception.ResourceNotFoundException;
import com.tcs.challenge.client.mapper.ClientMapper;
import com.tcs.challenge.client.model.Client;
import com.tcs.challenge.client.repository.ClientRepository;
import com.tcs.challenge.client.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private static final String CLIENT_ID_PREFIX = "CLI-";

    private final ClientRepository clientRepository;
    private final ClientEventPublisher eventPublisher;
    private final PasswordEncoder passwordEncoder;
    private final AccountServiceClient accountServiceClient;

    @Override
    @Transactional
    public ClientResponseDTO create(ClientRequestDTO request) {
        if (clientRepository.existsByIdentification(request.getIdentification())) {
            throw new DuplicateResourceException("Cliente", "identificación", request.getIdentification());
        }

        Client client = ClientMapper.toEntity(request);
        String generatedClientId = CLIENT_ID_PREFIX + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        client.setClientId(generatedClientId);
        client.setPassword(passwordEncoder.encode(client.getPassword()));
        client = clientRepository.save(client);

        eventPublisher.publish(ClientEventDTO.builder()
                .eventType("created")
                .clientId(client.getClientId())
                .name(client.getName())
                .identification(client.getIdentification())
                .build());
        return ClientMapper.toResponseDTO(client);
    }

    @Override
    @Transactional
    public ClientResponseDTO update(String clientId, ClientRequestDTO request) {
        Client client = clientRepository.findByClientId(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "ID de cliente", clientId));

        if (!client.getIdentification().equals(request.getIdentification())
                && clientRepository.existsByIdentification(request.getIdentification())) {
            throw new DuplicateResourceException("Cliente", "identificación", request.getIdentification());
        }

        client.setName(request.getName());
        client.setGender(request.getGender());
        client.setAge(request.getAge());
        client.setIdentification(request.getIdentification());
        client.setAddress(request.getAddress());
        client.setPhone(request.getPhone());
        client.setPassword(passwordEncoder.encode(request.getPassword()));
        client.setStatus(request.getStatus());

        client = clientRepository.save(client);
        eventPublisher.publish(ClientEventDTO.builder()
                .eventType("updated")
                .clientId(client.getClientId())
                .name(client.getName())
                .identification(client.getIdentification())
                .build());
        return ClientMapper.toResponseDTO(client);
    }

    @Override
    @Transactional
    public void delete(String clientId) {
        Client client = clientRepository.findByClientId(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "ID de cliente", clientId));

        if (accountServiceClient.hasActiveAccounts(clientId)) {
            throw new ClientHasActiveAccountsException(clientId);
        }

        clientRepository.delete(client);
        eventPublisher.publish(ClientEventDTO.builder()
                .eventType("deleted")
                .clientId(client.getClientId())
                .name(client.getName())
                .identification(client.getIdentification())
                .build());
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponseDTO findByClientId(String clientId) {
        Client client = clientRepository.findByClientId(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "ID de cliente", clientId));
        return ClientMapper.toResponseDTO(client);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponseDTO> findAll() {
        return clientRepository.findAll().stream()
                .map(ClientMapper::toResponseDTO)
                .toList();
    }

}
