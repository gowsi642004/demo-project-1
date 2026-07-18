
package com.example.demo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)

public class ResourceAlreadyExist extends RuntimeException{

    private String resourceName;
     private String fieldName;
   

      public ResourceAlreadyExist (String resourceName, String fieldName) {

        super(String.format("%s : The field value %s is already exist",  resourceName,fieldName));

        this.fieldName= fieldName;
        this.resourceName = resourceName;
      }
    
}
