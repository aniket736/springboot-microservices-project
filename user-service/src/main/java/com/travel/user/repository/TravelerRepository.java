package com.travel.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travel.user.entity.Traveler;

public interface TravelerRepository extends JpaRepository<Traveler, Long> {

}
