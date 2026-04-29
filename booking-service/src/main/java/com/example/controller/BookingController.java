package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.BookingRequestDto;
import com.example.dto.BookingResponseDto;
import com.example.service.BookingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {
	private final BookingService bookingService;
	
	@PostMapping
	public BookingResponseDto createBooking(@Valid @RequestBody BookingRequestDto dto) {
		return bookingService.createBooking(dto);
	}
	
	@GetMapping("/{id}")
	public BookingResponseDto getBookingById(@PathVariable Long id) {
		return bookingService.getBookingById(id);
	}
	
	@GetMapping
	public List<BookingResponseDto> getAllBookings(){
		return bookingService.getAllBookings();
	}
	
	@PutMapping("/{id}")
	public BookingResponseDto updateBooking(@PathVariable Long id, @Valid @RequestBody BookingRequestDto dto) {
		return bookingService.updateBookings(id, dto);
	}
	
	@DeleteMapping("/{id}")
	public String deleteBookingsById(@PathVariable Long id) {
		bookingService.deleteById(id);
		return "bookings is deleted for id:"+id;
	}

}
