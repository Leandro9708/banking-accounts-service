package com.tcs.challenge.account.exception;

public class InsufficientBalanceException extends BusinessException {

    public InsufficientBalanceException(String accountNumber) {
        super("INSUFFICIENT_BALANCE",
                "Insufficient balance for account: %s".formatted(accountNumber));
    }

}
