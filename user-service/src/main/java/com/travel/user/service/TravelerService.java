package com.travel.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.travel.user.dto.TravelerRequestDto;
import com.travel.user.dto.TravelerResponseDto;
import com.travel.user.entity.Traveler;
import com.travel.user.exception.TravelerNotFoundException;
import com.travel.user.mapper.TravelerMapper;
import com.travel.user.repository.TravelerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TravelerService {
	
	private final TravelerRepository travelerRepository;
	
	// CREATE
    public TravelerResponseDto saveTraveler(TravelerRequestDto dto) {
        Traveler traveler=TravelerMapper.toEntity(dto);
        Traveler saved= travelerRepository.save(traveler);
        return TravelerMapper.toDto(saved);
    }
	
    // READ by ID
    @Cacheable(value = "travelers", key = "#id")
    public TravelerResponseDto getTraveler(Long id) {
    	System.out.println("DB call for traveler id:"+id);
        Traveler t = travelerRepository.findById(id)
                .orElseThrow(() -> new TravelerNotFoundException("Traveler not found"));
        return TravelerMapper.toDto(t);
    }

    // READ ALL
    public List<TravelerResponseDto> getAllTravelers() {
        return travelerRepository.findAll().stream()
                .map(TravelerMapper::toDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    @CacheEvict(value = "travelers", key = "#id")
    public TravelerResponseDto updateTraveler(Long id, TravelerRequestDto dto) {
        Traveler t = travelerRepository.findById(id)
                .orElseThrow(() -> new TravelerNotFoundException("Traveler not found"));

        t.setName(dto.getName());
        t.setEmail(dto.getEmail());
        t.setPhone(dto.getPhone());

        Traveler updated = travelerRepository.save(t);
        return TravelerMapper.toDto(updated);
    }

    // DELETE
    @CacheEvict(value = "travelers", key = "#id")
    public void deleteTraveler(Long id) {
        Traveler t = travelerRepository.findById(id)
                .orElseThrow(() -> new TravelerNotFoundException("Traveler not found"));
        travelerRepository.delete(t);
    }

}
