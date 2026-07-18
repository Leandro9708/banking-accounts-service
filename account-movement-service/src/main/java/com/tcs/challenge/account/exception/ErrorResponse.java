package com.tcs.challenge.account.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class ErrorResponse {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private final LocalDateTime timestamp;

    private final int status;

    private final String error;

    private final String code;

    private final String message;

    private final String path;

    private final List<ValidationError> details;

    @Getter
    @Builder
    @AllArgsConstructor
    public static class ValidationError {
        private final String field;
        private final String message;
    }

}
