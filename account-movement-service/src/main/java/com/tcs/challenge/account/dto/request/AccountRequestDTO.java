package com.tcs.challenge.account.dto.request;

import com.tcs.challenge.account.model.AccountType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequestDTO {

    @NotBlank(message = "accountNumber is required")
    @Size(max = 20)
    private String accountNumber;

    @NotNull(message = "accountType is required")
    private AccountType accountType;

    @NotNull(message = "initialBalance is required")
    @PositiveOrZero(message = "initialBalance must be zero or positive")
    @DecimalMax(value = "999999999.99", message = "initialBalance must not exceed 999999999.99")
    private BigDecimal initialBalance;

    @NotNull(message = "status is required")
    private Boolean status;

    @NotBlank(message = "clientId is required")
    @Size(max = 20)
    private String clientId;

}
