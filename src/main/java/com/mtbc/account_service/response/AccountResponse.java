package com.mtbc.account_service.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mtbc.account_service.dto.AccountDTO;
import com.mtbc.account_service.dto.CustomerAccountDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountResponse {
    private Long customerNumber;
    private AccountDTO accountDTO;
    private int transactionStatusCode;
    private String transactionStatusDescription;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<CustomerAccountDTO> customerAccountDTOs;
}