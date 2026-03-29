package com.mtbc.account_service.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTypeTest {

    @Test
    void shouldReturnEnumFromCode() {
        assertEquals(AccountType.S, AccountType.fromValue("S"));
        assertEquals(AccountType.C, AccountType.fromValue("C"));

        // case-insensitive
        assertEquals(AccountType.S, AccountType.fromValue("s"));
        assertEquals(AccountType.C, AccountType.fromValue("c"));
    }

    @Test
    void shouldReturnEnumFromDescription() {
        assertEquals(AccountType.S, AccountType.fromValue("Savings"));
        assertEquals(AccountType.C, AccountType.fromValue("Checking"));

        // case-insensitive
        assertEquals(AccountType.S, AccountType.fromValue("savings"));
        assertEquals(AccountType.C, AccountType.fromValue("checking"));
    }

    @Test
    void shouldThrowExceptionForInvalidValue() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> AccountType.fromValue("InvalidType"));

        assertTrue(exception.getMessage().contains("Invalid account type: InvalidType"));
    }
}
