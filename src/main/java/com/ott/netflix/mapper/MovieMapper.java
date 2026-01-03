package com.ott.netflix.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.ott.netflix.DTO.MovieRequestDTO;
import com.ott.netflix.entity.Movie;

@Mapper(componentModel = "spring")
public interface MovieMapper 
{
	Movie dtoTOEntity(MovieRequestDTO movieDTO);

	MovieRequestDTO entityToDTO (Movie movie);
	
	List<Movie> dtoListToEntity(List<MovieRequestDTO> movieDTOList);
	
	List<MovieRequestDTO> entityListToDTO(List<Movie> movieList);
}
