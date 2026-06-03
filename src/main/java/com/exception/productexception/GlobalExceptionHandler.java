package com.exception.productexception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.exception.model.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(DuplicateProductException.class)
	public ResponseEntity<ErrorResponse>duplicateProductExceptionHandler
	(DuplicateProductException dpxe , WebRequest webRequest){
		
		ErrorResponse errorResponse = new ErrorResponse(dpxe.getMessage()
				,webRequest.getDescription(false),"DUPLICATE PRODUCT FOUND");
		return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
		
	}

	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResponse>ProductNotFoundExceptionHandler
	(ProductNotFoundException poxc , WebRequest webRequest){
		
		ErrorResponse errorResponse = new ErrorResponse(poxc.getMessage()
				,webRequest.getDescription(false)," PRODUCT NOT FOUND");
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
		
	}
	
}
