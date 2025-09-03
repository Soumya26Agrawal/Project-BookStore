package com.soumyaragrawal.bookstore.error;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {

    private LocalDateTime timestamp;
    private String message;
    private HttpStatus status;



    public ApiError(){
        this.timestamp=LocalDateTime.now();
    }

    public ApiError(String message, HttpStatus status){
        this();
        this.message=message;
        this.status=status;
    }

    public HttpStatusCode getStatusCode() {
        return status;
    }
    public String getMessage() {
        return message;
    }
}
