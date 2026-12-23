package com.example.demo.carpark;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class globalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException e){
        String message=e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return build(HttpStatus.BAD_REQUEST,"VALIDATION_ERROR",message);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse>handleNotReadable(HttpMessageNotReadableException e){
        return build(HttpStatus.BAD_REQUEST,"INVALID_REQUEST_BODY","khong doc duoc");
    }
    @ExceptionHandler(apiException.class)
    public ResponseEntity<ErrorResponse>handleApi(apiException e){
        return build(e.getStatus(),e.getCode(),e.getMessage());
    }
    private ResponseEntity<ErrorResponse> build(HttpStatus status,String code,String message){
        return ResponseEntity.status(status).body(new ErrorResponse(code,message));
    }
}
