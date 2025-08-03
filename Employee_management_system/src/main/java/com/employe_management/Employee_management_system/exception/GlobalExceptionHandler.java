package com.employe_management.Employee_management_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice  //applies to all controllers
public class GlobalExceptionHandler {

    //when a request has invalid data , and dto is annotate as @Valid, spring throws MethoddArgumentValidException
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidation(MethodArgumentNotValidException ex){
        Map<String, String> errors =new HashMap<>();

        /*
        * This loops through all the validation errors and puts them into the map.
            error.getField() → e.g., "email"
            error.getDefaultMessage() → e.g., "Email is required"
            */
        ex.getBindingResult().getFieldErrors().forEach(error ->{ errors.put(error.getField(), error.getDefaultMessage());

    } );
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);


}

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<?> handleResourceNotFound(EmployeeNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());

    }

    @ExceptionHandler(AttendanceAlreadyExistsException.class)
    public ResponseEntity<String> handleAttendanceAlreadyExists(AttendanceAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntime(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error: " + ex.getMessage());
    }
}

//methodArgumentValidException--> for validation errors
//ResourceNotFoundException-> custom not-found errors

// todo- runtime or custom exception

//@ControllerAdvice-> This tells Spring Boot:
//  > “Hey! Apply the logic in this class to **all controllers**.”
//- It’s like a **global exception handler middleware**.

