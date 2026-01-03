package com.ott.netflix.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExpection 
{
	@ExceptionHandler(OttResourseNotFound.class)
	public ResponseEntity<ErrorPage> movieCustomException (OttResourseNotFound ex)
	{
		ErrorPage page=new ErrorPage(ex.getMessage(), LocalDateTime.now(), HttpStatus.BAD_REQUEST.value());
		return ResponseEntity.ok(page);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorPage> moviePredefinedException(Exception ex){
		ErrorPage page=new ErrorPage(ex.getMessage(), LocalDateTime.now(), HttpStatus.BAD_REQUEST.value());
		return ResponseEntity.ok(page);
		
	}
}
