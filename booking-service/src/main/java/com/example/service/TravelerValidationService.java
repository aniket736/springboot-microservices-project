package com.example.service;

import org.springframework.stereotype.Service;

import com.example.dto.TravelerResponseDto;
import com.example.exception.UserServiceUnavailableException;
import com.example.feign.UserClient;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TravelerValidationService {
	
	private final UserClient userClient;
	
	@CircuitBreaker(name = "userServiceCB", fallbackMethod = "userFallback")
	@Retry(name = "userServiceRetry")
	public TravelerResponseDto validateUser(Long travelerId) {
		return userClient.getTraveler(travelerId);
	}
	
	public TravelerResponseDto userFallback(Long travelerId, Throwable ex) {
		throw new UserServiceUnavailableException("User Service is Down");
	}

}
