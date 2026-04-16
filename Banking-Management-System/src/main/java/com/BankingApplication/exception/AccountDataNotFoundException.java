package com.BankingApplication.exception;

public class AccountDataNotFoundException extends RuntimeException {
	
	public AccountDataNotFoundException(String message) {
		super(message);
	}

}
