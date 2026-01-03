package com.ott.netflix.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ott.netflix.DTO.MovieRequestDTO;
import com.ott.netflix.entity.Movie;
import com.ott.netflix.service.MovieService;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/movieAPI")
public class MovieAPI 
{
	@Autowired
	private MovieService service;
	
	@PostMapping("/add/{movieTypeId}/{contentTypeId}")
	public ResponseEntity<String>  addMovie(@PathVariable Long movieTypeId,
											@PathVariable Long contentTypeId,
											@RequestPart("movieDTO") String movieRequestDTO,
											@RequestPart("movieFile") MultipartFile movieFile,
											@RequestPart("thumbnail") MultipartFile thumbnail)
	{
		ObjectMapper mapper = new ObjectMapper();
		MovieRequestDTO movieRequest = mapper.readValue(movieRequestDTO, MovieRequestDTO.class);
		
		
		Movie movie = service.addMovie(movieTypeId,contentTypeId,movieRequest,movieFile,thumbnail);
		return new ResponseEntity<String>(movie.getTitle()+" is save",HttpStatus.CREATED);
	}
	
	@PostMapping("/addBulk")
	public ResponseEntity<String>  addMovie(@RequestBody List<MovieRequestDTO> movieDTOList){
		String bulkmovie = service.addBulkMovie(movieDTOList);
		return new ResponseEntity<String>(bulkmovie,HttpStatus.CREATED);
	}
	
	@GetMapping("/showAll")
	public ResponseEntity<List<MovieRequestDTO>>  showAllMovie(){
		List<MovieRequestDTO> all = service.findAll();
		return new ResponseEntity<List<MovieRequestDTO>>(all,HttpStatus.OK);
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<MovieRequestDTO>  findById(@PathVariable Long id){
		MovieRequestDTO byId = service.findById(id);
		return new ResponseEntity<MovieRequestDTO>(byId,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<String>  deleteById(@PathVariable Long id){
	         service.deleteById(id);
		return new ResponseEntity<String>(id+" : Movie ID is deleted",HttpStatus.OK);
	}

}
