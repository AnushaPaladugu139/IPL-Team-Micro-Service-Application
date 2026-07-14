package com.anu.advice;

@SuppressWarnings("serial")
public class PlayerNotFoundException extends RuntimeException 
{
	
	public PlayerNotFoundException() {
		super();
		}
	public   PlayerNotFoundException(String msg) {
		super(msg);
	}


}
