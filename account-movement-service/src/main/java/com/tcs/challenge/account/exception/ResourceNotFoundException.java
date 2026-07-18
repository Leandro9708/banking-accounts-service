package com.tcs.challenge.account.exception;

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String resource, String field, String value) {
        super("RESOURCE_NOT_FOUND",
                "%s no encontrado con %s: %s".formatted(resource, field, value));
    }

}
