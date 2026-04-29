package com.example.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDto {
	private Long bookingId;
	private Long travelerId;
	private String source;
	private String destination;
	private LocalDate travelDate;
	private String status;

}
