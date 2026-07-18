package com.example.demo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class EmailExist extends RuntimeException{

     private String message;

     public EmailExist (String message) {

        super(message);
        this.message = message;
     }

    
}
