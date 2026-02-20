package com.kemalkeskin.task_pulse.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class AllExceptionHandler {

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetails exceptionHandlerValidation(MethodArgumentNotValidException methodArgumentNotValidException){

        ValidationException validationException=new ValidationException();
        validationException.setMessage("Validation Exceptions");
        validationException.setErrors(new HashMap<String, String>());

        for (FieldError fieldError : methodArgumentNotValidException.getBindingResult().getFieldErrors()) {
            validationException.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());

        }

        return validationException;

    }


}
