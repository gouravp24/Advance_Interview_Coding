package com.igr.controller.adviser;

import java.net.http.HttpHeaders;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.igr.customexception.EmptyInputException;

@ControllerAdvice
public class MyControllerAdviser {
	
	@ExceptionHandler(EmptyInputException.class)
	public ResponseEntity<String> handleEmptyInput(EmptyInputException emptyInputException ){
		return new ResponseEntity<String>("Input Field id empty, please look into it",HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<String> handleNoSuchElementException(NoSuchElementException noSuchElementException ){
		return new ResponseEntity<String>("No value present in Db, Please change your request",HttpStatus.NOT_FOUND);
	}
	
	protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex,HttpHeaders headers,WebRequest request){
		return new ResponseEntity<Object>("Please change your http method type",HttpStatus.NOT_FOUND);

	}
	
	
	
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	