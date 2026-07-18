package com.tcs.challenge.account.mapper;

import com.tcs.challenge.account.dto.response.MovementResponseDTO;
import com.tcs.challenge.account.model.Movement;

public final class MovementMapper {

    private MovementMapper() {
    }

    public static MovementResponseDTO toResponseDTO(Movement movement) {
        return MovementResponseDTO.builder()
                .id(movement.getId())
                .date(movement.getDate())
                .movementType(movement.getMovementType())
                .value(movement.getValue())
                .balance(movement.getBalance())
                .accountNumber(movement.getAccount().getAccountNumber())
                .build();
    }

}
