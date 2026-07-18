package com.tcs.challenge.account.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class MovementRequestDTO {

    @NotBlank(message = "accountNumber is required")
    @Size(max = 20)
    private String accountNumber;

    @NotNull(message = "value is required")
    @DecimalMin(value = "-999999999.99", message = "value must be between -999999999.99 and 999999999.99")
    @DecimalMax(value = "999999999.99", message = "value must be between -999999999.99 and 999999999.99")
    private BigDecimal value;

}
