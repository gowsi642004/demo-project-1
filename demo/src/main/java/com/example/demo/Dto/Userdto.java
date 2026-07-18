package com.example.demo.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Userdto {

    private Long id;
    @NotBlank
    private String name;
      @NotBlank
     private String password;
    @NotEmpty
    @Email
    private String email;
       @NotBlank
    private String role;
  
}
