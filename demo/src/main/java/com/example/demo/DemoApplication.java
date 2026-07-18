package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.modelmapper.ModelMapper;

@SpringBootApplication
public class DemoApplication {

	    @Bean
     ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();  
         return modelMapper;
    }


//        modelMapper.createTypeMap(UserDto.class, User.class)
//                .addMapping(UserDto::getEmail, User::setId);
//
//        modelMapper.createTypeMap(User.class, UserDto.class)
//                .addMapping(User::getEmail, UserDto::setId);


	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}

