package com.example.demo.Dto;

import com.example.demo.Entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserRegisterdto {

       private String name;
    private String email;
    private String password;
    private Role role;
    
}
