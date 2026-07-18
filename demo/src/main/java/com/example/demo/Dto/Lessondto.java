package com.example.demo.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Lessondto {

    private Long id;
    private String title;
       private String content;

    private Long courseId;

    
}
