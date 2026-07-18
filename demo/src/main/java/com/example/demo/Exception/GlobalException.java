package com.example.demo.Exception;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
// import org.springframework.lang.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import io.micrometer.common.lang.NonNull;


@ControllerAdvice
public class GlobalException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)

    public ResponseEntity<ErrorDetails> excep (ResourceNotFoundException e , WebRequest webRequest) {

        ErrorDetails errorDetails = new ErrorDetails(

              LocalDateTime.now(),
              e.getMessage(),
              webRequest.getDescription(false),"USER_NOT_FOUND" );
        
        return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND); 
    }

     @ExceptionHandler(EmailExist.class)

    public ResponseEntity<ErrorDetails> excep (EmailExist e , WebRequest webRequest) {

        ErrorDetails errorDetails = new ErrorDetails(

              LocalDateTime.now(),
              e.getMessage(),
              webRequest.getDescription(false),"EMAIL_ALREADY_EXIST" );
        
        return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST); 
    }

     @ExceptionHandler(ResourceAlreadyExist.class)

    public ResponseEntity<ErrorDetails> excep (ResourceAlreadyExist e , WebRequest webRequest) {

        ErrorDetails errorDetails = new ErrorDetails(

              LocalDateTime.now(),
              e.getMessage(),
              webRequest.getDescription(false),"THE_FIELD_VALUE_IS_ALREADY_EXIST" );
        
        return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND); 
    }

     @ExceptionHandler(Exception.class)

    public ResponseEntity<ErrorDetails> excep (Exception e , WebRequest webRequest) {

        ErrorDetails errorDetails = new ErrorDetails(

              LocalDateTime.now(),
              e.getMessage(),
              webRequest.getDescription(false),"SERVER_ERROR" );
        
        return new ResponseEntity<>(errorDetails,HttpStatus.SERVICE_UNAVAILABLE); 
    }
    // @Nullable

       protected  @NonNull ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                            HttpHeaders headers, HttpStatusCode status,
                                                                            WebRequest request) {


          Map <String,String> errors = new HashMap<>();
          
           List<ObjectError> objectErrors = ex.getBindingResult().getAllErrors();

        objectErrors.forEach(objectError -> {
            FieldError fieldError = (FieldError) objectError;
            String fieldName = fieldError.getField();
            String fieldValue = objectError.getDefaultMessage();

            errors.put(fieldName, fieldValue);
        });

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
                                                                            }


    

