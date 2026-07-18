package com.tcs.challenge.client.exception;

public class ClientHasActiveAccountsException extends BusinessException {

    public ClientHasActiveAccountsException(String clientId) {
        super("CLIENT_HAS_ACTIVE_ACCOUNTS",
                "Cannot delete client %s because it has active accounts. Delete or deactivate all accounts first.".formatted(clientId));
    }
}
