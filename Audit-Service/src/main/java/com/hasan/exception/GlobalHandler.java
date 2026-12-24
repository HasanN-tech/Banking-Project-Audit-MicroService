package com.hasan.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandler {

	@ExceptionHandler(Exception.class)
	public String handle(Exception e) {
		return e.getMessage();
	}
}
