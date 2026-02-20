package com.biblioteca.exception;

import java.util.Map;

public class ApiError {
    private int status;
    private String message;
    private Map<String, String> errors;

    public static ApiError of(int status, String message, Map<String, String> errors) {
        ApiError a = new ApiError();
        a.status = status;
        a.message = message;
        a.errors = errors;
        return a;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

}
