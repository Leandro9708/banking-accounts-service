package com.tcs.challenge.client.mapper;

import com.tcs.challenge.client.dto.request.ClientRequestDTO;
import com.tcs.challenge.client.dto.response.ClientResponseDTO;
import com.tcs.challenge.client.model.Client;

public final class ClientMapper {

    private ClientMapper() {
    }

    public static Client toEntity(ClientRequestDTO dto) {
        Client client = new Client();
        client.setName(dto.getName());
        client.setGender(dto.getGender());
        client.setAge(dto.getAge());
        client.setIdentification(dto.getIdentification());
        client.setAddress(dto.getAddress());
        client.setPhone(dto.getPhone());
        client.setPassword(dto.getPassword());
        client.setStatus(dto.getStatus());
        return client;
    }

    public static ClientResponseDTO toResponseDTO(Client client) {
        return ClientResponseDTO.builder()
                .id(client.getId())
                .clientId(client.getClientId())
                .name(client.getName())
                .gender(client.getGender())
                .age(client.getAge())
                .identification(client.getIdentification())
                .address(client.getAddress())
                .phone(client.getPhone())
                .status(client.getStatus())
                .build();
    }

}
