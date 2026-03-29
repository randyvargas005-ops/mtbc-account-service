package com.mtbc.account_service.restcontroller;

import com.mtbc.account_service.dto.CustomerAccountDTO;
import com.mtbc.account_service.service.CustomerAccountService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebMvcTest(CustomerAccountController.class)
class CustomerAccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerAccountService customerAccountService;

    @Test
    void shouldCreateCustomerAccount() throws Exception {
        // given
        Long customerNumber = 12345L;

        CustomerAccountDTO requestDTO = CustomerAccountDTO.builder()
                .accountNumber(1234567L)
                .accountType("Savings")
                .availableBalance(BigDecimal.valueOf(1000))
                .build();

        CustomerAccountDTO savedDTO = CustomerAccountDTO.builder()
                .accountNumber(1234567L)
                .accountType("Savings")
                .availableBalance(BigDecimal.valueOf(1000))
                .build();

        when(customerAccountService.createCustomerAccount(eq(customerNumber), any(CustomerAccountDTO.class)))
                .thenReturn(savedDTO);

        // when
//        mockMvc.perform(post("/api/v1/customeraccount/{customerNumber}", customerNumber)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {
//                                    "accountNumber": 1234567,
//                                    "accountType": "Savings",
//                                    "availableBalance": 1000
//                                }
//                                """))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.accountNumber").value("1234567"))
//                .andExpect(jsonPath("$.accountType").value("Savings"))
//                .andExpect(jsonPath("$.availableBalance").value(1000))
//                .andExpect(jsonPath("$.transactionStatusCode").value(201))
//                .andExpect(jsonPath("$.transactionStatusDescription")
//                        .value("Customer account created"));

        mockMvc.perform(post("/api/v1/customeraccount/{customerNumber}", customerNumber)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\n" +
                                "  \"accountNumber\": 1234567,\n" +
                                "  \"accountType\": \"Savings\",\n" +
                                "  \"availableBalance\": 1000\n" +
                                "}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNumber").value("1234567"))
                .andExpect(jsonPath("$.accountType").value("Savings"))
                .andExpect(jsonPath("$.availableBalance").value(1000))
                .andExpect(jsonPath("$.transactionStatusCode").value(201))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Customer account created"));

        // verify service is called
        verify(customerAccountService).createCustomerAccount(eq(customerNumber), any(CustomerAccountDTO.class));
    }

    @Test
    void shouldFailValidationWhenDTOInvalid() throws Exception {
        Long customerNumber = 12345L;

        // missing accountType
//        mockMvc.perform(post("/api/v1/customeraccount/{customerNumber}", customerNumber)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {
//                                    "accountNumber": "12346",
//                                    "availableBalance": 1000
//                                }
//                                """))
//                .andExpect(status().isBadRequest());

        mockMvc.perform(post("/api/v1/customeraccount/{customerNumber}", customerNumber)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\n" +
                                "  \"accountNumber\": \"12346\",\n" +
                                "  \"availableBalance\": 1000\n" +
                                "}"))
                .andExpect(status().isBadRequest());
    }
}
