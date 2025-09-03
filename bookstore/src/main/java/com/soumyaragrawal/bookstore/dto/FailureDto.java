package com.soumyaragrawal.bookstore.dto;

import org.springframework.http.HttpStatus;

public class FailureDto {
    private String message;
    private HttpStatus status;

    public FailureDto(String m, HttpStatus s){
        message=m;
        status=s;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
