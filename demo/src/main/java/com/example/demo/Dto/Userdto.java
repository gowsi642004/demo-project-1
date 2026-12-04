package com.example.demo.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Userdto {

    private Long id;
    @NotBlank(message = "Full name is required.")
    private String name;
      @NotBlank(message = "Password is required.")
     private String password;
    @NotBlank(message = "Email is required.")
    @Email(message = "Enter a valid email address.")
    private String email;
       @NotBlank(message = "Please choose a role.")
       @Pattern(regexp = "ROLE_(STUDENT|INSTRUCTOR|ADMIN)", message = "Please choose a valid role.")
    private String role;
  
}
