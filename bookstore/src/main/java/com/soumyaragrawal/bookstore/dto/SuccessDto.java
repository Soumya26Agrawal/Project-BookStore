package com.soumyaragrawal.bookstore.dto;

import org.springframework.http.HttpStatus;

public class SuccessDto {
    private String message;
    private HttpStatus status;
    public SuccessDto(String message,HttpStatus status){
        this.message=message;
        this.status=status;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
