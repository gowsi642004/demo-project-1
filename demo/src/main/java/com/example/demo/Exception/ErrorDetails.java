package com.example.demo.Exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDetails {

        private LocalDateTime time;
        private String message;
        private String path;
        private String errorCode;
    
}
