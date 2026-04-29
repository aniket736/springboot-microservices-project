package com.travel.user.mapper;

import com.travel.user.dto.TravelerRequestDto;
import com.travel.user.dto.TravelerResponseDto;
import com.travel.user.entity.Traveler;

public class TravelerMapper {

    public static Traveler toEntity(TravelerRequestDto dto) {
        Traveler traveler = new Traveler();
        traveler.setName(dto.getName());
        traveler.setEmail(dto.getEmail());
        traveler.setPhone(dto.getPhone());
        return traveler;
    }

    public static TravelerResponseDto toDto(Traveler traveler) {
        return new TravelerResponseDto(
                traveler.getTravelerId(),
                traveler.getName(),
                traveler.getEmail(),
                traveler.getPhone()
        );
    }
}
