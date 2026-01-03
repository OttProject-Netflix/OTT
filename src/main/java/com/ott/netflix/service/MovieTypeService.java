package com.ott.netflix.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ott.netflix.DTO.MovieTypeRequestDTO;
import com.ott.netflix.entity.MovieType;
import com.ott.netflix.exception.OttResourseNotFound;
import com.ott.netflix.repository.MovieTypeRepository;

@Service
public class MovieTypeService {

	@Autowired
	private MovieTypeRepository movieRepo;

	public String saveMovieType(MovieTypeRequestDTO movie) {

		MovieType movietype=new MovieType();
		movietype.setType(movie.getType());
	
		MovieType save = movieRepo.save(movietype);
		return save.getType()+" is save";
	}

	public String movieTypeUpdate(Long id,MovieTypeRequestDTO movie) {

		MovieType movietype = movieRepo.findById(id).orElseThrow(()->new OttResourseNotFound("Id is not found"));
		 
		movietype.setType(movie.getType());
		 MovieType save = movieRepo.save(movietype);
		 return save.getType()+" is update";
	}
	
	public String movieTypeDelete(Long id) {

		MovieType movietype = movieRepo.findById(id).orElseThrow(()->new OttResourseNotFound("Id is not found"));
		
		movieRepo.delete(movietype);
		 return movietype.getType()+" is Deleted";
	}

	public List<MovieTypeRequestDTO> movieTypeshow() {

		List<MovieType> all = movieRepo.findAll();
		List<MovieTypeRequestDTO> list = new ArrayList<>();
		
		for(MovieType val:all) {
			MovieTypeRequestDTO dto=new MovieTypeRequestDTO();
			BeanUtils.copyProperties(val, dto);
			list.add(dto);
		}
		
		 return list;
	}

}