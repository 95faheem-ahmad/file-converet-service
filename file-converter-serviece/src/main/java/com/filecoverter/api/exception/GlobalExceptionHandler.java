package com.filecoverter.api.exception;

import org.springframework.http.HttpStatus;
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
	

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse>handleIllegalException(Exception ex){
		return new  ResponseEntity<>(ApiResponse.error(ex.getMessage()),HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse>handlelException(Exception ex){
		return new  ResponseEntity<>(ApiResponse.error(ex.getMessage()),HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
