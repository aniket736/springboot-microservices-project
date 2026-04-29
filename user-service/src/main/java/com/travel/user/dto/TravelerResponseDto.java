package com.travel.user.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TravelerResponseDto implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long travelerId;
	private String name;
	private String email;
	private String phone;

}
