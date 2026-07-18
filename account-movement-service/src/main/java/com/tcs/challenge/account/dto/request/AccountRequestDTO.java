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

    @NotBlank(message = "número de cuenta es requerido")
    @Size(max = 20)
    private String accountNumber;

    @NotNull(message = "tipo de cuenta es requerido")
    private AccountType accountType;

    @NotNull(message = "saldo inicial es requerido")
    @PositiveOrZero(message = "el saldo inicial debe ser cero o positivo")
    @DecimalMax(value = "999999999.99", message = "el saldo inicial no debe exceder 999999999.99")
    private BigDecimal initialBalance;

    @NotNull(message = "estado es requerido")
    private Boolean status;

    @NotBlank(message = "cliente es requerido")
    @Size(max = 20)
    private String clientId;

}
