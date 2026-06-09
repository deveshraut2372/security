package com.devesh.product.utilite;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordEncoderImpl {


    public static void main(String[] args) {

     PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();

        System.out.println( passwordEncoder.encode("12345678"));




    }

}
