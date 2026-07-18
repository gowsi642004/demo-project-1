package com.example.demo.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Coursedto {

   private Long id;
   private String courseName;
   private String description;
   private String duration;
   private String mediaUrl;
   private Double price;
    //  private String instructorName;
    //  private Long instructorId;

    private boolean approved;
   
    
}
