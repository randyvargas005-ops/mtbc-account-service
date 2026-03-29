package com.mtbc.account_service.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomerAccountResponse {

    private Long accountNumber;
    private String accountType;

    private BigDecimal availableBalance;

    private int transactionStatusCode;
    private String transactionStatusDescription;
}
