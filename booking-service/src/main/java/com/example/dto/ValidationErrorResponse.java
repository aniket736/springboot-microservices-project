package com.example.dto;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ValidationErrorResponse {
	private LocalDateTime timestamp;
    private int status;
    private Map<String, String> errors;
    private String path;

}
