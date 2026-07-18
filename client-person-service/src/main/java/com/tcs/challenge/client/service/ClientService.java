package com.tcs.challenge.client.service;

import com.tcs.challenge.client.dto.request.ClientRequestDTO;
import com.tcs.challenge.client.dto.response.ClientResponseDTO;

import java.util.List;

public interface ClientService {

    ClientResponseDTO create(ClientRequestDTO request);

    ClientResponseDTO update(String clientId, ClientRequestDTO request);

    void delete(String clientId);

    ClientResponseDTO findByClientId(String clientId);

    List<ClientResponseDTO> findAll();

}
