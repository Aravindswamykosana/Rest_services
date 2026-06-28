package com.aravind.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.aravind.model.Error;

@RestControllerAdvice
public class ExceptionHandler1 {
	
	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<Error> handlerError(Exception ex){
		Error error =new Error();
		error.setMsg(ex.getMessage());
		error.setCode("arma12345");
		error.setDate(LocalDateTime.now());
		return new ResponseEntity<Error>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(value = UserNotFound.class)
	public ResponseEntity<Error> handlerError(UserNotFound ex){
		Error error =new Error();
		error.setMsg(ex.getMessage());
		error.setCode("arma55555");
		error.setDate(LocalDateTime.now());
		return new ResponseEntity<Error>(error,HttpStatus.BAD_REQUEST);
	}
}
