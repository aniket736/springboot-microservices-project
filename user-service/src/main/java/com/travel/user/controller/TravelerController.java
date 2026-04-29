package com.travel.user.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travel.user.dto.TravelerRequestDto;
import com.travel.user.dto.TravelerResponseDto;
import com.travel.user.service.TravelerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/travelers")
@RequiredArgsConstructor
public class TravelerController {
	private final TravelerService travelerService;
	
	@PostMapping("/saveTraveler")
	public TravelerResponseDto saveTraveler(@RequestBody TravelerRequestDto dto) {
		return travelerService.saveTraveler(dto);
	}
	
	@GetMapping("/{id}")
	public TravelerResponseDto get(@PathVariable Long id) {
		return travelerService.getTraveler(id);
	}
	
	@GetMapping("/getAllTravelers")
	public List<TravelerResponseDto> getAll() {
		return travelerService.getAllTravelers();
	}
	
	@PutMapping("/updateTraveler/{id}")
	public TravelerResponseDto updateTraveler(@PathVariable Long id, @RequestBody TravelerRequestDto dto) {
		return travelerService.updateTraveler(id, dto);
	}
	
	@DeleteMapping("/deleteTraveler/{id}")
	public void deleteTravelerById(@PathVariable Long id) {
	    travelerService.deleteTraveler(id);
	}

}
