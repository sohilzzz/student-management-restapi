package com.example._student_management_restApi.exception;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<Map<String,Object>> handleEmployeeNotFound(EmployeeNotFoundException exception){
		Map<String,Object> error = new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("status", 404);
		error.put("error", "Not Found Student , Please Try again Mr. Akhtar");
		error.put("message", exception.getMessage());
	
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	}
	
	
	//Validation Exception
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,Object>> handleValidException(MethodArgumentNotValidException ex){
		
		Map<String,Object> response = new HashMap<>();
		response.put("timestamp",LocalDate.now());
		response.put("status", 400);
		response.put("error", "Validation Failed please enter correct data");
		
		Map<String,String> fieldErrors = new HashMap<>();

        for(FieldError error : ex.getBindingResult().getFieldErrors()){
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }

        response.put("errors", fieldErrors);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		
	
		
	}
	
}
