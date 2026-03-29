package com.mtbc.account_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CustomerAccountDTO {
    private Long accountNumber;

    @NotBlank(message = "Account Type is required")
    private String accountType;
    @NotNull( message = "Available balance is required")
    private BigDecimal availableBalance;

    @JsonIgnore
    private Long customerNumber;
}
