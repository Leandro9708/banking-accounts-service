package com.tcs.challenge.account.mapper;

import com.tcs.challenge.account.dto.request.AccountRequestDTO;
import com.tcs.challenge.account.dto.response.AccountResponseDTO;
import com.tcs.challenge.account.model.Account;

public final class AccountMapper {

    private AccountMapper() {
    }

    public static Account toEntity(AccountRequestDTO dto) {
        Account account = new Account();
        account.setAccountNumber(dto.getAccountNumber());
        account.setAccountType(dto.getAccountType());
        account.setInitialBalance(dto.getInitialBalance());
        account.setCurrentBalance(dto.getInitialBalance());
        account.setStatus(dto.getStatus());
        account.setClientId(dto.getClientId());
        return account;
    }

    public static AccountResponseDTO toResponseDTO(Account account) {
        return AccountResponseDTO.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType())
                .initialBalance(account.getInitialBalance())
                .currentBalance(account.getCurrentBalance())
                .status(account.getStatus())
                .clientId(account.getClientId())
                .build();
    }

}
