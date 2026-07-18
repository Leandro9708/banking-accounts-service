package com.tcs.challenge.account.exception;

public class InsufficientBalanceException extends BusinessException {

    public InsufficientBalanceException(String accountNumber) {
        super("INSUFFICIENT_BALANCE",
                "Saldo no disponible para la cuenta: %s".formatted(accountNumber));
    }

}
