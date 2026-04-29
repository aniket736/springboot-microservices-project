package com.example.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.dto.ValidationErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(BookingNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleBookingNotFound(
			BookingNotFoundException ex, 
			HttpServletRequest request){
		
		ErrorResponse error=new ErrorResponse(
				HttpStatus.NOT_FOUND.value(), 
				ex.getMessage(), 
				request.getRequestURI());
		
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception ex, HttpServletRequest request){
		ErrorResponse error=new ErrorResponse(
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Internal server error",
				request.getRequestURI());
		
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
				
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ValidationErrorResponse> handleValidationException(
	        MethodArgumentNotValidException ex,
	        HttpServletRequest request) {
		
		Map<String, String> errors = new HashMap<>();

	    ex.getBindingResult().getFieldErrors()
	            .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

	    ValidationErrorResponse response = new ValidationErrorResponse(
	            LocalDateTime.now(),
	            HttpStatus.BAD_REQUEST.value(),
	            errors,
	            request.getRequestURI()
	    );

	    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
	
//	@ExceptionHandler(feign.FeignException.class)
//	public ResponseEntity<ErrorResponse> handleFeignException(
//	        feign.FeignException ex,
//	        HttpServletRequest request) {
//
//	    String errorMessage = "Downstream service error";
//
//	    try {
//	        String responseBody = ex.contentUTF8();
//	        if (responseBody != null && responseBody.contains("error")) {
//	            errorMessage = responseBody
//	                    .substring(responseBody.indexOf("\"error\":\"") + 9);
//	            errorMessage = errorMessage.substring(0, errorMessage.indexOf("\""));
//	        }
//	    } catch (Exception ignored) {}
//
//	    HttpStatus status;
//	    if (ex.status() == -1) {
//	        status = HttpStatus.SERVICE_UNAVAILABLE; // ⭐ CRITICAL
//	    } else {
//	        status = HttpStatus.valueOf(ex.status());
//	    }
//
//	    ErrorResponse error = new ErrorResponse(
//	            status.value(),
//	            errorMessage,
//	            request.getRequestURI()
//	    );
//
//	    return ResponseEntity.status(status).body(error);
//	}

	
	@ExceptionHandler(UserServiceUnavailableException.class)
	public ResponseEntity<ErrorResponse> handleUserServiceDown(
	        UserServiceUnavailableException ex,
	        HttpServletRequest request) {

	    ErrorResponse error = new ErrorResponse(
	            HttpStatus.SERVICE_UNAVAILABLE.value(),
	            ex.getMessage(),
	            request.getRequestURI()
	    );

	    return new ResponseEntity<>(error, HttpStatus.SERVICE_UNAVAILABLE);
	}




}
