package com.shopping.website.exception;

public class DuplicateCategoryException extends RuntimeException
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 661025521712222513L;
	
	private String message;
	
	public DuplicateCategoryException(String message) {
		super();
		this.message = message;
	}
	@Override
	public String getMessage() {
		return message;
	}
}
