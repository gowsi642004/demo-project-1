
package com.example.demo.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI LmsOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("LMS System API")
                        .version("1.0")
                        .description("REST API documentation for the LMS System.")
                        .contact(new Contact()
                                .name("gowsalya")
                                .email("gowsalya642004@gmail.com")));
    }
}