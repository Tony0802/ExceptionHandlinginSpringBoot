package com.exception.model;

import java.time.LocalDateTime;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ErrorResponse {
	
	LocalDateTime timeStamb;
	String errorMessge;
	String errorDetails;
	String errorCode;
	
	public ErrorResponse(String errorMessge, String errorDetails, String errorCode) {
		super();
		this.timeStamb = LocalDateTime.now();
		this.errorMessge = errorMessge;
		this.errorDetails = errorDetails;
		this.errorCode = errorCode;
	}
	

}
