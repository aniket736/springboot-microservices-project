package com.example.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDto {
	
	@NotNull(message = "Traveler ID is required")
	private Long travelerId;
	
	@NotBlank(message = "Source is required")
	private String source;
	
	@NotBlank(message = "Destination is required")
	private String destination;
	
	@NotNull(message = "Travel date is required")
	@Future(message = "Travel date must be in future")
	private LocalDate travelDate;

}
