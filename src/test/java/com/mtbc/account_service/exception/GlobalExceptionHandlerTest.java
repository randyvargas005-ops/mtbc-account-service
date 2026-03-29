package com.mtbc.account_service.exception;

import com.mtbc.account_service.response.AccountResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.core.MethodParameter;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler exceptionHandler;

    @BeforeEach
    void setUp() {
        exceptionHandler = new GlobalExceptionHandler();
    }

    @Test
    void shouldHandleValidationErrors() throws NoSuchMethodException {
        FieldError fieldError = new FieldError("accountDTO", "customerEmail", "Email is invalid");

        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "accountDTO");
        bindingResult.addError(fieldError);

        Method method = DummyController.class.getMethod("dummyMethod");
        MethodParameter methodParameter = new MethodParameter(method, -1); // -1 for object-level
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(methodParameter, bindingResult);

        AccountResponse response = exceptionHandler.handleValidationErrors(ex);

        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getTransactionStatusCode());
        assertEquals("Email is invalid", response.getTransactionStatusDescription());
    }

    @Test
    void shouldHandleDuplicateEmail() {
        DataIntegrityViolationException ex = new DataIntegrityViolationException("Duplicate email");

        AccountResponse response = exceptionHandler.handleDuplicateEmail(ex);

        assertEquals(HttpStatus.CONFLICT.value(), response.getTransactionStatusCode());
        assertEquals("Customer email already exists", response.getTransactionStatusDescription());
    }

    @Test
    void shouldHandleGeneralException() {
        RuntimeException ex = new RuntimeException("Something went wrong");

        AccountResponse response = exceptionHandler.handleGeneralException(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), response.getTransactionStatusCode());
        assertEquals("An unexpected error occurred", response.getTransactionStatusDescription());
    }

    @Test
    void shouldHandleTypeMismatch() {
        // Simulate a path variable type mismatch, e.g., /api/v1/account/abc
        MethodArgumentTypeMismatchException ex = new MethodArgumentTypeMismatchException(
                "abc",        // value
                Long.class,   // required type
                "customerNumber", // parameter name
                null,         // method parameter
                null          // cause
        );

        AccountResponse response = exceptionHandler.handleTypeMismatch(ex).getBody();

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getTransactionStatusCode());
        assertEquals("Invalid value 'abc' for parameter 'customerNumber'. Must be a number.",
                response.getTransactionStatusDescription());
    }

    private static class DummyController {
        public void dummyMethod() {
            // empty method just for MethodParameter
        }
    }
}