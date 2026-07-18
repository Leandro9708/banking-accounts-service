package com.tcs.challenge.account.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponseDTO {

    private String clientId;
    private List<AccountReport> accounts;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AccountReport {
        private String accountNumber;
        private String accountType;
        private BigDecimal initialBalance;
        private BigDecimal currentBalance;
        private Boolean status;
        private List<MovementReport> movements;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MovementReport {
        private String date;
        private String movementType;
        private BigDecimal value;
        private BigDecimal balance;
    }

}
