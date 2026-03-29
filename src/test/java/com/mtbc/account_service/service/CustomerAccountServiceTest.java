package com.mtbc.account_service.service;

import com.mtbc.account_service.dto.CustomerAccountDTO;
import com.mtbc.account_service.entity.Account;
import com.mtbc.account_service.entity.CustomerAccount;
import com.mtbc.account_service.enums.AccountType;
import com.mtbc.account_service.repository.AccountRepository;
import com.mtbc.account_service.repository.CustomerAccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CustomerAccountServiceTest {

    @Mock
    private CustomerAccountRepository customerAccountRepository;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private CustomerAccountService customerAccountService;

    @Test
    void shouldConvertEntityToDTO(){

        CustomerAccount ca = new CustomerAccount();
        ca.setAccountNumber(1234567L);
        ca.setAccountType(AccountType.S);
        ca.setAvailableBalance(BigDecimal.valueOf(1000));

        CustomerAccountDTO dto = customerAccountService.toCustomerAccountDTO(ca);

        assertEquals(1234567L, dto.getAccountNumber());
        assertEquals("Savings", dto.getAccountType());
        assertEquals(BigDecimal.valueOf(1000), dto.getAvailableBalance());
    }


    @Test
    void shouldConvertDTOToEntity(){

        CustomerAccountDTO dto = CustomerAccountDTO.builder()
                .accountNumber(987654321L)
                .accountType(String.valueOf(AccountType.S))
                .availableBalance(BigDecimal.valueOf(10000))
                .build();

        CustomerAccount account = customerAccountService.toCustomerAccount(dto);

        assertEquals(987654321L, account.getAccountNumber());
        assertEquals(AccountType.S, account.getAccountType());
        assertEquals(BigDecimal.valueOf(10000),account.getAvailableBalance());
    }

    @Test
    void shouldCreateCustomerAccount(){
        Long customerNumber = 22222222L;

        Account account = new Account();
        account.setCustomerNumber(customerNumber);

        CustomerAccountDTO inputDTO = CustomerAccountDTO.builder()
                .accountType("Savings")
                .availableBalance(BigDecimal.valueOf(1000))
                .build();

        CustomerAccount savedCA = new CustomerAccount();
        savedCA.setAccountNumber(11111111L);
        savedCA.setAccountType(AccountType.S);
        savedCA.setAvailableBalance(BigDecimal.valueOf(1000));

        when(accountRepository.findByCustomerNumber(customerNumber))
                .thenReturn(Optional.of(account));

        when(customerAccountRepository.save(any(CustomerAccount.class)))
                .thenReturn(savedCA);


        CustomerAccountDTO result = customerAccountService.createCustomerAccount(customerNumber, inputDTO);

        assertNotNull(result);
        assertEquals("Savings", result.getAccountType());
        verify(customerAccountRepository).save(any(CustomerAccount.class));
    }

    @Test
    void shouldThrowExceptionWhenCustomerNotFound(){
        Long customerNumber = 1234567L;

        CustomerAccountDTO inputDTO = CustomerAccountDTO.builder()
                .accountType(String.valueOf(AccountType.S))
                .availableBalance(BigDecimal.valueOf(1000))
                .build();

        when(accountRepository.findByCustomerNumber(customerNumber))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () ->
                customerAccountService.createCustomerAccount(customerNumber, inputDTO));
    }
}
