package com.mtbc.account_service.service;

import com.mtbc.account_service.dto.AccountDTO;
import com.mtbc.account_service.dto.CustomerAccountDTO;
import com.mtbc.account_service.entity.Account;
import com.mtbc.account_service.enums.AccountType;
import com.mtbc.account_service.entity.CustomerAccount;
import com.mtbc.account_service.repository.AccountRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountDTO toAccountDTO(Account account){
        List<CustomerAccountDTO> accountDTOs =
                Optional.ofNullable(account.getCustomerAccounts())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(ca -> CustomerAccountDTO.builder()
                                .accountNumber(ca.getAccountNumber())
                                .accountType(ca.getAccountType().getDescription())
                                .availableBalance(ca.getAvailableBalance())
                                .build())
                        .collect(Collectors.toList());

        return AccountDTO.builder()
                .customerNumber(account.getCustomerNumber())
                .customerName(account.getCustomerName())
                .customerEmail(account.getCustomerEmail())
                .customerMobile(account.getCustomerMobile())
                .address1(account.getAddress1())
                .address2(account.getAddress2())
                .customerAccountDTOs(accountDTOs)
                        .build();
    }

    public Account toAccount(AccountDTO accountDTO){
        Account account = new Account();
        account.setCustomerNumber(accountDTO.getCustomerNumber());
        account.setCustomerName(accountDTO.getCustomerName());
        account.setCustomerMobile(accountDTO.getCustomerMobile());
        account.setCustomerEmail(accountDTO.getCustomerEmail());
        account.setAddress1(accountDTO.getAddress1());
        account.setAddress2(accountDTO.getAddress2());

        List<CustomerAccount> customerAccounts =
                Optional.ofNullable(accountDTO.getCustomerAccountDTOs())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(dto -> {
                            CustomerAccount ca = new CustomerAccount();
                            ca.setAccountNumber(dto.getAccountNumber());
                            ca.setAccountType(AccountType.fromValue(dto.getAccountType()));
                            ca.setAvailableBalance(dto.getAvailableBalance());
                            ca.setAccount(account);
                            return ca;
                        })
                        .collect(Collectors.toList());

        account.setCustomerAccounts(customerAccounts);

        return account;
    }

    @Transactional
    public AccountDTO createAccount(AccountDTO accountDTO){
        accountDTO.setCustomerNumber(generateCustomerNumber());
        Account account = toAccount(accountDTO);
        Account savedAccount = accountRepository.save(account);
        return toAccountDTO(savedAccount);
    }

    public Account getAccountEntityByCustomerNumber(long customerNumber){
        return accountRepository.findByCustomerNumber(customerNumber)
                .orElse(null);
    }

    private Long generateCustomerNumber() {
        Long number;
        do {
            number = ThreadLocalRandom.current()
                    .nextLong(10000000L, 99999999L);
        } while (accountRepository.existsByCustomerNumber(number));
        return number;
    }
}
