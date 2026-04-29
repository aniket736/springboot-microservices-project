package com.example.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.common.dto.BookingEvent;
import com.example.dto.BookingRequestDto;
import com.example.dto.BookingResponseDto;
import com.example.dto.TravelerResponseDto;
import com.example.entity.Booking;
import com.example.exception.BookingNotFoundException;
import com.example.exception.UserServiceUnavailableException;
import com.example.feign.UserClient;
import com.example.kafkaproducer.BookingEventProducer;
import com.example.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {
	
	private final BookingRepository bookingRepository;
	private final TravelerValidationService travelerValidationService;
	private final BookingEventProducer bookingEventProducer;
	
	public BookingResponseDto createBooking(BookingRequestDto dto) {

	   travelerValidationService.validateUser(dto.getTravelerId()); // just validation

	    Booking booking = new Booking();
	    booking.setTravelerId(dto.getTravelerId());
	    booking.setSource(dto.getSource());
	    booking.setDestination(dto.getDestination());
	    booking.setTravelDate(dto.getTravelDate());
	    booking.setStatus("CREATED");
	    Booking booking1=bookingRepository.save(booking);
	    
	    BookingEvent event=new BookingEvent();
	    event.setBookingId(booking1.getBookingId());
	    event.setAmount(5000.0);
	    bookingEventProducer.sendBookingEvent(event);
	   
	    return mapToResponse(booking1);
	}
	
	//get
	public BookingResponseDto getBookingById(Long id) {
		Booking booking=bookingRepository.findById(id).
		orElseThrow(()-> new BookingNotFoundException("Booking not found"));
		return mapToResponse(booking);
	}
	
	//get all
	public List<BookingResponseDto> getAllBookings(){
		return bookingRepository.findAll()
				.stream().map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	//update
	public BookingResponseDto updateBookings(Long id, BookingRequestDto dto) {
		Booking saved=bookingRepository.findById(id).
		orElseThrow(()->new BookingNotFoundException("Booking not found"));
		saved.setDestination(dto.getDestination());
		saved.setSource(dto.getSource());
		saved.setTravelDate(dto.getTravelDate());
		
		return mapToResponse(bookingRepository.save(saved));
		
	}
	
	//Delete
	public String deleteById(Long id) {
		if(!bookingRepository.existsById(id)) {
			throw new BookingNotFoundException("Booking not found");
		}
		bookingRepository.deleteById(id);
		return "record id deleted for id:"+id;
	}
	//mapper
	private BookingResponseDto mapToResponse(Booking booking) {
		return new BookingResponseDto(
				booking.getBookingId(), 
				booking.getTravelerId(), 
				booking.getSource(), 
				booking.getDestination(), 
				booking.getTravelDate(), 
				booking.getStatus());
	}
	
}
