package com.devesh.product.configuration.Exceptions.CustomeException;

import org.springframework.web.bind.annotation.ExceptionHandler;



public class UsernameNotFoundException {

    String message;

    public UsernameNotFoundException(String message) {
        this.message = message;
    }
}
