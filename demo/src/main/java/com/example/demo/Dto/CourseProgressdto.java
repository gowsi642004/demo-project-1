package com.example.demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseProgressdto {

    //   private Long lessonId;
    // private boolean completed;

       private Long courseId;

    private String courseName;

    private long completedLessons;

    private long totalLessons;

    private int progressPercentage;
    
}
