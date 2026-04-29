package com.payment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.payment.entity.Payment;
import com.payment.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {
	
	private final PaymentRepository paymentRepository;
	
	public Payment save(Payment payment) {
		return paymentRepository.save(payment);
	}
	
	public List<Payment> getAll(){
		return paymentRepository.findAll();
	}

}
