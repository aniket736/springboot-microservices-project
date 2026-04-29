package com.example.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.dto.TravelerResponseDto;


@FeignClient(name="user-service")
public interface UserClient {
	
	@GetMapping("/travelers/{id}")
	public TravelerResponseDto getTraveler(@PathVariable Long id);

}
