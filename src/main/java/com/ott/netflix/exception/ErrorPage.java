package com.ott.netflix.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorPage {
	private String message;
	private LocalDateTime time;
	private Integer status;
}
