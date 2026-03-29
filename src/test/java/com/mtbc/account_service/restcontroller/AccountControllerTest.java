package com.mtbc.account_service.restcontroller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mtbc.account_service.dto.AccountDTO;
import com.mtbc.account_service.entity.Account;
import com.mtbc.account_service.entity.CustomerAccount;
import com.mtbc.account_service.enums.AccountType;
import com.mtbc.account_service.service.AccountService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AccountController.class)
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService accountService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateAccount() throws Exception {
        AccountDTO responseDTO = AccountDTO.builder()
                .customerNumber(12345678L)
                .build();

        when(accountService.createAccount(any(AccountDTO.class)))
                .thenReturn(responseDTO);

        AccountDTO requestDTO = AccountDTO.builder()
                .customerName("John Doe")
                .customerMobile("09123456789")
                .customerEmail("john@test.com")
                .address1("Addr1")
                .customerAccountDTOs(Collections.emptyList())
                .build();

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerNumber").exists())
                .andExpect(jsonPath("$.transactionStatusCode").value(201))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Customer account created"));
    }

    @Test
    void shouldReturnAccountWhenFound() throws Exception {

        Account account = new Account();
        account.setCustomerNumber(12345678L);
        account.setCustomerName("John Doe");
        account.setCustomerEmail("john@test.com");
        account.setCustomerMobile("09123");

        CustomerAccount ca = new CustomerAccount();
        ca.setAccountNumber(11111111L);
        ca.setAccountType(AccountType.S);
        ca.setAvailableBalance(BigDecimal.valueOf(1000));
        ca.setAccount(account);

//        account.setCustomerAccounts(List.of(ca));
        account.setCustomerAccounts(Collections.singletonList(ca));

        when(accountService.getAccountEntityByCustomerNumber(12345678L))
                .thenReturn(account);

        mockMvc.perform(get("/api/v1/account/12345678"))
                .andExpect(status().isFound())
                .andExpect(jsonPath("$.customerNumber").value(12345678L))
                .andExpect(jsonPath("$.customerName").value("John Doe"))
                .andExpect(jsonPath("$.transactionStatusCode").value(302));
    }

    @Test
    void shouldReturnCustomerNotFound() throws Exception {

        when(accountService.getAccountEntityByCustomerNumber(99999999L))
                .thenReturn(null);

        mockMvc.perform(get("/api/v1/account/99999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.transactionStatusCode").value(404))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Customer Not Found"));
    }
}
