package com.devesh.product.configuration.Exceptions;

import com.devesh.product.configuration.Exceptions.CustomeException.UsernameNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class ExceptionHandlers {


//    @ExceptionHandler( value = UsernameNotFoundException.class)
    public ResponseEntity<String> UsernameNotFoundException(String message, WebRequest request)
    {
//        super(message);
        return new ResponseEntity<>(message,HttpStatus.OK);
    }

}
