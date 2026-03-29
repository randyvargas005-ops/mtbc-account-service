package com.mtbc.account_service.service;

import com.mtbc.account_service.dto.AccountDTO;
import com.mtbc.account_service.dto.CustomerAccountDTO;
import com.mtbc.account_service.entity.Account;
import com.mtbc.account_service.entity.CustomerAccount;
import com.mtbc.account_service.enums.AccountType;
import com.mtbc.account_service.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void shouldConvertAccountToDTO(){
        Account account = new Account();
        account.setCustomerNumber(1234567L);
        account.setCustomerName("Randy Santiago");
        account.setCustomerEmail("randy.santiago@gmail.com");
        account.setCustomerMobile("09129876543");
        account.setAddress1("Address1");
        account.setAddress2("Address2");

        CustomerAccount ca = new CustomerAccount();
        ca.setAccountNumber(2132323L);
        ca.setAccountType(AccountType.S);
        ca.setAvailableBalance(BigDecimal.valueOf(500));
        ca.setAccount(account);

        account.setCustomerAccounts(Collections.singletonList(ca));

        AccountDTO dto = accountService.toAccountDTO(account);

        assertEquals(account.getCustomerNumber(), dto.getCustomerNumber());
        assertEquals("Randy Santiago", dto.getCustomerName());
        assertEquals(1, dto.getCustomerAccountDTOs().size());
        assertEquals(2132323L, dto.getCustomerAccountDTOs().get(0).getAccountNumber());
    }

    @Test
    void shouldConvertDTOToAccount(){
        CustomerAccountDTO caDTO = CustomerAccountDTO.builder()
                .accountNumber(2132399L)
                .accountType("Savings")
                .availableBalance(BigDecimal.valueOf(4000))
                .build();

        AccountDTO dto = AccountDTO.builder()
                .customerNumber(10023433L)
                .customerName("Melba Rose")
                .customerMobile("09028765432")
                .customerEmail("melba.rose@gmail.com")
                .address1("Addr1")
                .address2("Addr2")
                .customerAccountDTOs(Collections.singletonList(caDTO))
                .build();

        Account account = accountService.toAccount(dto);

        assertEquals(dto.getCustomerName(), account.getCustomerName());
        assertEquals(1, account.getCustomerAccounts().size());
        assertEquals(2132399L, account.getCustomerAccounts().get(0).getAccountNumber());
    }


    @Test
    void shouldCreateAccount(){
        AccountDTO acctDTO = AccountDTO.builder()
                .customerName("Test User")
                .customerEmail("test.user@gmail.com")
                .customerMobile("09123456789")
                .build();

        Account savedAccount = new Account();
        savedAccount.setCustomerNumber(11111111L);
        savedAccount.setCustomerName("Test User");

        when(accountRepository.save(any(Account.class)))
                .thenReturn(savedAccount);

        AccountDTO result = accountService.createAccount(acctDTO);

        assertNotNull(result);
        verify(accountRepository).save(any(Account.class));

    }
}
