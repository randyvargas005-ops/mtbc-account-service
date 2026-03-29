package com.mtbc.account_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountDTO {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    private Long customerNumber;

    @NotBlank(message = "Customer mobile is required")
    private String customerMobile;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String customerEmail;

    @NotBlank(message = "Address 1 is required")
    private String address1;

    private String address2;

    @Builder.Default
    private List<CustomerAccountDTO> customerAccountDTOs = new ArrayList<>();
}
