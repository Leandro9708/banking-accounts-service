package com.tcs.challenge.account.controller;

import com.tcs.challenge.account.dto.request.AccountRequestDTO;
import com.tcs.challenge.account.dto.response.AccountResponseDTO;
import com.tcs.challenge.account.service.AccountService;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponseDTO> create(@Valid @RequestBody AccountRequestDTO request) {
        AccountResponseDTO response = accountService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{accountNumber}")
    public ResponseEntity<AccountResponseDTO> update(
            @PathVariable String accountNumber,
            @Valid @RequestBody AccountRequestDTO request) {
        AccountResponseDTO response = accountService.update(accountNumber, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{accountNumber}")
    public ResponseEntity<Void> delete(@PathVariable String accountNumber) {
        accountService.delete(accountNumber);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponseDTO> findByAccountNumber(@PathVariable String accountNumber) {
        AccountResponseDTO response = accountService.findByAccountNumber(accountNumber);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDTO>> findAll() {
        List<AccountResponseDTO> response = accountService.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/client/{clientId}/active")
    public ResponseEntity<Boolean> hasActiveAccounts(@PathVariable String clientId) {
        boolean hasActive = accountService.hasActiveAccounts(clientId);
        return ResponseEntity.ok(hasActive);
    }

}
