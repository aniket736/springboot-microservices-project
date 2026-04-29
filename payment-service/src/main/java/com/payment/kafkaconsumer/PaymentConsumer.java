package com.payment.kafkaconsumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.common.dto.BookingEvent;
import com.payment.entity.Payment;
import com.payment.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentConsumer {
	
	private final PaymentRepository paymentRepository;
	
	@KafkaListener(topics = "booking-topic", groupId = "payment-group")
	public void consume(BookingEvent bookingEvent) {
		Payment payment=new Payment();
		payment.setBookingId(bookingEvent.getBookingId());
		payment.setAmount(bookingEvent.getAmount());
		payment.setStatus("PENDING");
		
		paymentRepository.save(payment);
		System.out.println("Payment created for bookingId:"+bookingEvent.getBookingId());
	}

}
