 package com.example.demo.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LessonResourcedto {

    private Long id;

    private String fileName;

    private String fileType;

    private String filePath;

}
