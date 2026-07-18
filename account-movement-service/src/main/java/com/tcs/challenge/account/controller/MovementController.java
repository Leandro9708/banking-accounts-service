package com.tcs.challenge.account.controller;

import com.tcs.challenge.account.dto.request.MovementRequestDTO;
import com.tcs.challenge.account.dto.response.MovementResponseDTO;
import com.tcs.challenge.account.service.MovementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
public class MovementController {

    private final MovementService movementService;

    @PostMapping
    public ResponseEntity<MovementResponseDTO> create(@Valid @RequestBody MovementRequestDTO request) {
        MovementResponseDTO response = movementService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovementResponseDTO> findById(@PathVariable Long id) {
        MovementResponseDTO response = movementService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovementResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody MovementRequestDTO request) {
        MovementResponseDTO response = movementService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movementService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<MovementResponseDTO>> findByDateRange(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false) String accountNumber) {
        if (accountNumber != null) {
            return ResponseEntity.ok(movementService.findByAccountNumber(accountNumber));
        }
        if (startDate != null && endDate != null) {
            return ResponseEntity.ok(movementService.findByDateRange(startDate, endDate));
        }
        return ResponseEntity.ok(movementService.findAll());
    }

}
