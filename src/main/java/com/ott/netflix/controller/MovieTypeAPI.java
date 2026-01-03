package com.ott.netflix.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ott.netflix.DTO.MovieTypeRequestDTO;
import com.ott.netflix.service.MovieTypeService;

@RestController
@RequestMapping("/movietype-api")
public class MovieTypeAPI {
	
	@Autowired
	private MovieTypeService service;
	
	@PostMapping("/save")
	public ResponseEntity<String> saveMovieType(@RequestBody MovieTypeRequestDTO movieTypeRequestDTO){
		String saveMovieType = service.saveMovieType(movieTypeRequestDTO);
		return new ResponseEntity<String>(saveMovieType,HttpStatus.OK);
		
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateMovieType(@PathVariable Long id,@RequestBody MovieTypeRequestDTO movieTypeRequestDTO){
		String saveMovieType = service.movieTypeUpdate(id, movieTypeRequestDTO);
		return new ResponseEntity<String>(saveMovieType,HttpStatus.OK);
		
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteMovieType(@PathVariable Long id){
		String saveMovieType = service.movieTypeDelete(id);
		return new ResponseEntity<String>(saveMovieType,HttpStatus.OK);
		
	}
	
	@GetMapping("/show")
	public ResponseEntity<List<MovieTypeRequestDTO>> showMovieType(){
		 List<MovieTypeRequestDTO> movieTypeshow = service.movieTypeshow();
		return new ResponseEntity<>(movieTypeshow,HttpStatus.OK);
		
	}

}
