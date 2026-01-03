package com.ott.netflix.DTO;

import java.time.LocalDate;

import com.ott.netflix.entity.ContentType;
import com.ott.netflix.entity.MovieType;

import lombok.Data;

@Data
public class MovieRequestDTO {
	private String title;

	private String description;
	
	private String language;

	private Integer duration;

	private LocalDate releaseDate;

}
