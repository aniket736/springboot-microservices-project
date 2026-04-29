package com.travel.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="traveler")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Traveler {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long travelerId;
	
	@Column(nullable=false)
	private String name;
	
	@Column(nullable=false, unique = true)
	private String email;
	
	@Column(length=10)
	private String phone;
	

}
