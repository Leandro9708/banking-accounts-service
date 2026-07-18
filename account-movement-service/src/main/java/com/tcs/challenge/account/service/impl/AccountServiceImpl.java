package com.tcs.challenge.account.service.impl;

import com.tcs.challenge.account.client.ClientServiceClient;
import com.tcs.challenge.account.dto.request.AccountRequestDTO;
import com.tcs.challenge.account.dto.response.AccountResponseDTO;
import com.tcs.challenge.account.exception.DuplicateResourceException;
import com.tcs.challenge.account.exception.ResourceNotFoundException;
import com.tcs.challenge.account.mapper.AccountMapper;
import com.tcs.challenge.account.model.Account;
import com.tcs.challenge.account.repository.AccountRepository;
import com.tcs.challenge.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final ClientServiceClient clientServiceClient;

    @Override
    @Transactional
    public AccountResponseDTO create(AccountRequestDTO request) {
        if (accountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new DuplicateResourceException("Cuenta", "número de cuenta", request.getAccountNumber());
        }

        clientServiceClient.validateClientExists(request.getClientId());

        Account account = AccountMapper.toEntity(request);
        account = accountRepository.save(account);
        return AccountMapper.toResponseDTO(account);
    }

    @Override
    @Transactional
    public AccountResponseDTO update(String accountNumber, AccountRequestDTO request) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta", "número de cuenta", accountNumber));

        if (!account.getAccountNumber().equals(request.getAccountNumber())
                && accountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new DuplicateResourceException("Cuenta", "número de cuenta", request.getAccountNumber());
        }

        account.setAccountType(request.getAccountType());
        account.setInitialBalance(request.getInitialBalance());
        account.setStatus(request.getStatus());
        account.setClientId(request.getClientId());

        account = accountRepository.save(account);
        return AccountMapper.toResponseDTO(account);
    }

    @Override
    @Transactional
    public void delete(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta", "número de cuenta", accountNumber));
        accountRepository.delete(account);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponseDTO findByAccountNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta", "número de cuenta", accountNumber));
        return AccountMapper.toResponseDTO(account);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponseDTO> findByClientId(String clientId) {
        return accountRepository.findByClientId(clientId).stream()
                .map(AccountMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponseDTO> findAll() {
        return accountRepository.findAll().stream()
                .map(AccountMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasActiveAccounts(String clientId) {
        return accountRepository.existsByClientIdAndStatusTrue(clientId);
    }

}
