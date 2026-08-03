package com.easyride.app.exception;

public class ResourceNotFoundException extends RuntimeException{

	public ResourceNotFoundException(String message)
	{
		super(message);
	}
}
