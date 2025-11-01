package com.example.demo.exceptionhandling;

public class IdCannotBeZeroException extends RuntimeException{
	public IdCannotBeZeroException(String message) {
		super(message);
	}
}
