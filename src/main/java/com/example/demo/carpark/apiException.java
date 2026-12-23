package com.example.demo.carpark;
import org.springframework.http.HttpStatus;

public class apiException extends RuntimeException {
    private final HttpStatus status;
    private final String code;
    public apiException(HttpStatus status,String code,String message){
        super(message);
        this.status=status;
        this.code=code;
    }

    public String getCode() {
        return code;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
