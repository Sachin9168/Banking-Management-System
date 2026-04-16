package com.BankingApplication.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.BankingApplication.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(AddressDataNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> addressDataNotFoundException(
			AddressDataNotFoundException exception) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(exception.getMessage());
		response.setData("Failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(BankDataNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> bankDataNotFoundException(BankDataNotFoundException exception) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(exception.getMessage());
		response.setData("failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(AccountDataNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> accountDataNotFoundException(AccountDataNotFoundException exception) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(exception.getMessage());
		response.setData("failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ResponseStructure<String>> dataIntegrityViolationException(DataIntegrityViolationException exception) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		response.setStatusCode(HttpStatus.CONFLICT.value());
		response.setMessage(exception.getMessage());
		response.setData("failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.CONFLICT);
	}
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ResponseStructure<String>> runtimeException(RuntimeException exception) {

		ResponseStructure<String> response = new ResponseStructure<String>();

		response.setStatusCode(HttpStatus.CONFLICT.value());
		response.setMessage(exception.getMessage());
		response.setData("failure");

		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.CONFLICT);
	}
	
}
