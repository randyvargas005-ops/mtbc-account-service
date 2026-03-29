package com.mtbc.account_service.response;

import com.fasterxml.jackson.annotation.*;

import com.mtbc.account_service.dto.CustomerAccountDTO;
import lombok.Builder;
import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FullCustomerAccountResponse {
        private Long customerNumber;    // string for exam JSON
        private String customerName;
        private String customerMobile;
        private String customerEmail;
        private String address1;
        private String address2;

        @JsonIgnore
        @Builder.Default
        private Map<String, List<CustomerAccountDTO>> accountTypeMap = new HashMap<>();

        @JsonAnyGetter
        public Map<String, List<CustomerAccountDTO>> getAccounts() {
                return accountTypeMap;
        }

        private int transactionStatusCode;
        private String transactionStatusDescription;
}
