package com.mtbc.account_service.restcontroller;

import com.mtbc.account_service.dto.CustomerAccountDTO;
import com.mtbc.account_service.response.CustomerAccountResponse;
import com.mtbc.account_service.service.CustomerAccountService;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customeraccount")
public class CustomerAccountController {

    private final CustomerAccountService customerAccountService;

    public CustomerAccountController(CustomerAccountService customerAccountService) {
        this.customerAccountService = customerAccountService;
    }

    @PostMapping("/{customerNumber}")
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerAccountResponse createCustomerAccount(
            @Valid @RequestBody CustomerAccountDTO customerAccountDTO,
            @PathVariable Long customerNumber){

        CustomerAccountDTO savedDTO = customerAccountService.createCustomerAccount(customerNumber, customerAccountDTO);
        return CustomerAccountResponse.builder()
                .accountNumber(savedDTO.getAccountNumber())
                .accountType(savedDTO.getAccountType())
                .availableBalance(savedDTO.getAvailableBalance())
                .transactionStatusCode(HttpStatus.CREATED.value())
                .transactionStatusDescription("Customer account created")
                .build();

    }
}
