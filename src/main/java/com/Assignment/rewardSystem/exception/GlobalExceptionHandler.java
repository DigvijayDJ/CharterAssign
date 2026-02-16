package com.Assignment.rewardSystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidTransactionException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleInvalidTransaction(InvalidTransactionException ex) {
        return ex.getMessage();
    }
}
