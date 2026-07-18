package com.example.demo.Dto;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data

public class Enrollmentdto {

    private Long courseId;
    private String courseTitle;
    private String studentName;
     private String studentEmail;
    private LocalDateTime enrolledAt;
   
    
}
