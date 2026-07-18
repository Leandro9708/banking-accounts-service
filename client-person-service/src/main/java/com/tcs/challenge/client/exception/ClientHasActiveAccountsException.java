package com.tcs.challenge.client.exception;

public class ClientHasActiveAccountsException extends BusinessException {

    public ClientHasActiveAccountsException(String clientId) {
        super("CLIENT_HAS_ACTIVE_ACCOUNTS",
                "No se puede eliminar el cliente %s porque tiene cuentas activas. Elimine o desactive todas las cuentas primero.".formatted(clientId));
    }
}
