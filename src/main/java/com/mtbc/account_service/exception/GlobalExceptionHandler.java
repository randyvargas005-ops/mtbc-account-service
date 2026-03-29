package com.mtbc.account_service.exception;

import com.mtbc.account_service.response.AccountResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public AccountResponse handleValidationErrors(MethodArgumentNotValidException ex) {
        String errorMessage = "Validation error";

        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        if (fieldErrors != null && !fieldErrors.isEmpty()) {
            FieldError firstError = fieldErrors.get(0);
            if (firstError.getDefaultMessage() != null) {
                errorMessage = firstError.getDefaultMessage();
            } else {
                errorMessage = "Validation Error";
            }
        }

        return AccountResponse.builder()
                .transactionStatusCode(HttpStatus.BAD_REQUEST.value())
                .transactionStatusDescription(errorMessage)
                .build();
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<AccountResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String message = String.format(
                "Invalid value '%s' for parameter '%s'. Must be a number.",
                ex.getValue(), ex.getName()
        );

        return ResponseEntity.badRequest().body(
                AccountResponse.builder()
                        .transactionStatusCode(HttpStatus.BAD_REQUEST.value())
                        .transactionStatusDescription(message)
                        .build()
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public AccountResponse handleDuplicateEmail(DataIntegrityViolationException ex) {
        return AccountResponse.builder()
                .transactionStatusCode(HttpStatus.CONFLICT.value())
                .transactionStatusDescription("Customer email already exists")
                .build();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public AccountResponse handleGeneralException(Exception ex) {
        ex.printStackTrace();
        return AccountResponse.builder()
                .transactionStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .transactionStatusDescription("An unexpected error occurred")
                .build();
    }
}