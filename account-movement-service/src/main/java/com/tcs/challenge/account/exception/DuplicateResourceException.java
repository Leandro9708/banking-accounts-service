package com.tcs.challenge.account.exception;

public class DuplicateResourceException extends BusinessException {

    public DuplicateResourceException(String resource, String field, String value) {
        super("DUPLICATE_RESOURCE",
                "%s already exists with %s: %s".formatted(resource, field, value));
    }

}
