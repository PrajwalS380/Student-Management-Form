package com.example.demo.exceptionhandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {
	@ExceptionHandler(InvalidIdException.class)
	public ResponseEntity<String> invalid(InvalidIdException ie){
		return new ResponseEntity<String>(ie.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<String> notFound(StudentNotFoundException sn){
		return new ResponseEntity<String>(sn.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(IdCannotBeZeroException.class)
	public ResponseEntity<String> zeroFound(IdCannotBeZeroException ze){
		return new ResponseEntity<String>(ze.getMessage(), HttpStatus.BAD_REQUEST);
	}
}
