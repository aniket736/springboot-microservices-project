package com.example.kafkaproducer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.common.dto.BookingEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingEventProducer {
	
	private final KafkaTemplate<String, BookingEvent> kafkaTemplate;
	
	public void sendBookingEvent(BookingEvent event) {
		kafkaTemplate.send("booking-topic", event);
	}

}
