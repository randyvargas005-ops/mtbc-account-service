package com.mtbc.account_service.service;

import com.mtbc.account_service.dto.CustomerAccountDTO;
import com.mtbc.account_service.entity.Account;
import com.mtbc.account_service.enums.AccountType;
import com.mtbc.account_service.entity.CustomerAccount;
import com.mtbc.account_service.repository.AccountRepository;
import com.mtbc.account_service.repository.CustomerAccountRepository;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class CustomerAccountService {

    private final CustomerAccountRepository customerAccountRepository;
    private final AccountRepository accountRepository;

    public CustomerAccountService(CustomerAccountRepository customerAccountRepository, AccountRepository accountRepository) {
        this.customerAccountRepository = customerAccountRepository;
        this.accountRepository = accountRepository;
    }

    public CustomerAccountDTO toCustomerAccountDTO(CustomerAccount customerAccount){
        return CustomerAccountDTO.builder()
                .accountNumber(customerAccount.getAccountNumber())
                .accountType(customerAccount.getAccountType().getDescription())
                .availableBalance(customerAccount.getAvailableBalance())
                .build();

    }

    public CustomerAccount toCustomerAccount(CustomerAccountDTO customerAccountDTO){
        CustomerAccount ca = new CustomerAccount();
                ca.setAccountNumber(customerAccountDTO.getAccountNumber());
                ca.setAccountType(AccountType.fromValue(customerAccountDTO.getAccountType()));
                ca.setAvailableBalance(customerAccountDTO.getAvailableBalance());
                return ca;
    }

    public CustomerAccountDTO createCustomerAccount(Long customerNumber, CustomerAccountDTO dto){

        Account account = accountRepository
                .findByCustomerNumber(customerNumber)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerAccount customerAccount = new CustomerAccount();
        customerAccount.setAccountNumber(generateAccountNumber());
        customerAccount.setAccountType(AccountType.fromValue(dto.getAccountType()));
        customerAccount.setAvailableBalance(dto.getAvailableBalance());

        customerAccount.setAccount(account);

        CustomerAccount savedCA = customerAccountRepository.save(customerAccount);
        return toCustomerAccountDTO(savedCA);
    }

    private Long generateAccountNumber() {
        Long number;
        do {
            number = ThreadLocalRandom.current()
                    .nextLong(10000000L, 99999999L);
        } while (customerAccountRepository.existsByAccountNumber(number));
        return number;
    }
}
