package com.blogapplication.blog.exception;

public class EmailAlreadyExistsException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	public EmailAlreadyExistsException(String s){
		super(s);
	}
}
