package com.filecoverter.api.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.filecoverter.api.dto.ApiResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiResponse>handleIllegalException(IllegalArgumentException ex){
		return ResponseEntity.badRequest().body(ApiResponse.error(ex.getMessage()));
	}
}
