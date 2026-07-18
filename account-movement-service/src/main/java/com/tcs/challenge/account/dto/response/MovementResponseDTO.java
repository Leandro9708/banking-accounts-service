package com.tcs.challenge.account.dto.response;

import com.tcs.challenge.account.model.MovementType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovementResponseDTO {

    private Long id;
    private LocalDate date;
    private MovementType movementType;
    private BigDecimal value;
    private BigDecimal balance;
    private String accountNumber;

}
