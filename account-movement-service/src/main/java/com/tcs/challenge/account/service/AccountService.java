package com.tcs.challenge.account.service;

import com.tcs.challenge.account.dto.request.AccountRequestDTO;
import com.tcs.challenge.account.dto.response.AccountResponseDTO;

import java.util.List;

public interface AccountService {

    AccountResponseDTO create(AccountRequestDTO request);

    AccountResponseDTO update(String accountNumber, AccountRequestDTO request);

    void delete(String accountNumber);

    AccountResponseDTO findByAccountNumber(String accountNumber);

    List<AccountResponseDTO> findByClientId(String clientId);

    List<AccountResponseDTO> findAll();

    boolean hasActiveAccounts(String clientId);

}
