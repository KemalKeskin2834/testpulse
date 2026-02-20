package com.kemalkeskin.task_pulse.exception;

import java.util.Map;

public class ValidationException extends ProblemDetails{

   private  Map<String,String>errors;

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }
}
