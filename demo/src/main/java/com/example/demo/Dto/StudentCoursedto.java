 package com.example.demo.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentCoursedto {

    private Long courseId;
    private String courseName;
    private String description;
    private String duration;
    private String mediaUrl;
} 
