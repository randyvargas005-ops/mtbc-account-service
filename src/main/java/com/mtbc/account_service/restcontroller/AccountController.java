package com.mtbc.account_service.restcontroller;

import com.mtbc.account_service.dto.AccountDTO;
import com.mtbc.account_service.dto.CustomerAccountDTO;
import com.mtbc.account_service.entity.Account;
import com.mtbc.account_service.response.AccountResponse;
import com.mtbc.account_service.response.FullCustomerAccountResponse;
import com.mtbc.account_service.service.AccountService;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountDTO accountDTO) {
        AccountDTO savedDTO = accountService.createAccount(accountDTO);

        AccountResponse response = AccountResponse.builder()
                .customerNumber(savedDTO.getCustomerNumber())
                .transactionStatusCode(HttpStatus.CREATED.value())
                .transactionStatusDescription("Customer account created")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/{customerNumber}")
    public ResponseEntity<FullCustomerAccountResponse> getAccountByCustomerNumber(@PathVariable Long customerNumber){
        Account account = accountService.getAccountEntityByCustomerNumber(customerNumber);

        if(account == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(FullCustomerAccountResponse.builder()
                            .transactionStatusCode(404)
                            .transactionStatusDescription("Customer Not Found")
                            .build());
        }
        Map<String, List<CustomerAccountDTO>> groupedAccounts =
                account.getCustomerAccounts()
                        .stream()
                        .map(ca -> CustomerAccountDTO.builder()
                                .accountNumber(ca.getAccountNumber())
                                .accountType(ca.getAccountType().getDescription())
                                .availableBalance(ca.getAvailableBalance())
                                .build())
                        .collect(Collectors.groupingBy(
                                CustomerAccountDTO::getAccountType
                        ));

        FullCustomerAccountResponse response = FullCustomerAccountResponse.builder()
                .customerNumber(account.getCustomerNumber())
                .customerName(account.getCustomerName())
                .customerMobile(account.getCustomerMobile())
                .customerEmail(account.getCustomerEmail())
                .address1(account.getAddress1())
                .address2(account.getAddress2())
                .transactionStatusCode(HttpStatus.FOUND.value())
                .transactionStatusDescription("Customer Account Found")
                .build();

        response.getAccountTypeMap().putAll(groupedAccounts);

        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }
}
