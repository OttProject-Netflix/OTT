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

import com.ott.netflix.DTO.ContentTypeRequestDTO;
import com.ott.netflix.service.ContentTypeService;

@RestController
@RequestMapping("/contentType-api")
public class ContentTypeAPI {
	
	@Autowired
	private ContentTypeService service;

	@PostMapping("/save")
	public ResponseEntity<String> saveContentType(@RequestBody ContentTypeRequestDTO contentTypeRequestDTO){
		String saveMovieType = service.saveContent(contentTypeRequestDTO);
		return new ResponseEntity<String>(saveMovieType,HttpStatus.OK);
		
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateContentType(@PathVariable Long id,@RequestBody ContentTypeRequestDTO contentTypeRequestDTO){
		String saveMovieType = service.updateContent(id, contentTypeRequestDTO);
		return new ResponseEntity<String>(saveMovieType,HttpStatus.OK);
		
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteContentType(@PathVariable Long id){
		String saveMovieType = service.deleteContent(id);
		return new ResponseEntity<String>(saveMovieType,HttpStatus.OK);
		
	}
	
	@GetMapping("/show")
	public ResponseEntity<List<ContentTypeRequestDTO>> showContentType(){
		 List<ContentTypeRequestDTO> conentTypeshow = service.contentTypeshow();
		return new ResponseEntity<>(conentTypeshow,HttpStatus.OK);
		
	}
}

