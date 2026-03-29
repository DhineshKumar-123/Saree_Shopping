package com.shopping.website.exception;

public class InvalidIDException extends RuntimeException
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4357826316671841978L;

	private String message;
	
	public InvalidIDException(String message) {
		super();
		this.message = message;
	}
	
	@Override
	public String getMessage() {
		return message;
	}
}
