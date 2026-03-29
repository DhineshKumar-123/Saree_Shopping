package com.shopping.website.config;

import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.shopping.website.exception.DuplicateCategoryException;
import com.shopping.website.exception.InvalidIDException;



@RestControllerAdvice
public class GlobalExceptionHandler 
{
	@ExceptionHandler(InvalidIDException.class)
	public ErrorResponse invalidIDExceptionHandler(InvalidIDException e)
	{
		return ErrorResponse.create(e,HttpStatusCode.valueOf(404),e.getMessage());
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ErrorResponse DuplicateCategoryExceptionHandler(DuplicateCategoryException e)
	{
		return ErrorResponse.create(e,HttpStatusCode.valueOf(409),e.getMessage());
	}
}
