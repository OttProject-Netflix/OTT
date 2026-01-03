package com.ott.netflix.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ott.netflix.DTO.FileSave;
import com.ott.netflix.DTO.MovieRequestDTO;
import com.ott.netflix.entity.ContentType;
import com.ott.netflix.entity.Movie;
import com.ott.netflix.entity.MovieType;
import com.ott.netflix.exception.OttResourseNotFound;
import com.ott.netflix.mapper.MovieMapper;
import com.ott.netflix.repository.ContentTypeRepository;
import com.ott.netflix.repository.MovieRepository;
import com.ott.netflix.repository.MovieTypeRepository;

@Service
public class MovieService {
	@Autowired
	private MovieRepository repo ;
	
	@Autowired
	private MovieTypeRepository movieTypeRepository;
	
	@Autowired
	private ContentTypeRepository contentTypeRepository;
	
	@Autowired
	private MovieMapper mapper;
	
	@Autowired
	private FileSave fileSave ;

	public Movie addMovie(Long movieTypeId,Long contentTypeId,
							MovieRequestDTO movieRequest,
							MultipartFile movieFile,MultipartFile thumbnail)
	{
		Movie movie = mapper.dtoTOEntity(movieRequest);
		MovieType movieType = movieTypeRepository.findById(movieTypeId).get();
	   ContentType contentType = contentTypeRepository.findById(contentTypeId).get();
	   
	   
		movie.setMovieType(movieType);movie.setContentType(contentType);
		
		String moviesFile = fileSave.saveFile(movieFile, "movie");
		String posterFile = fileSave.saveFile(thumbnail, "thumbnail");
		
		movie.setPosterUrl(posterFile);
		movie.setMovieUrl(moviesFile);
		
		
		Movie save = repo.save(movie);

		return save;
	}
	
	public String addBulkMovie(List<MovieRequestDTO> movieRequestDTO) {
		
		List<Movie> dtoListToEntity = mapper.dtoListToEntity(movieRequestDTO);
		List<Movie> saveAll = repo.saveAll(dtoListToEntity);
		return saveAll.size()+" movie is save";
	}

	public MovieRequestDTO findById(Long id) {
		 Movie movie = repo.findById(id).orElseThrow(()->new OttResourseNotFound("Id is not Found"));
		 MovieRequestDTO entityToDto = mapper.entityToDTO(movie);
		return entityToDto;
	}
	
	public List<MovieRequestDTO> findAll() {
		List<Movie> all = repo.findAll();
		List<MovieRequestDTO> entityListToDto = mapper.entityListToDTO(all);
	Optional<List<MovieRequestDTO>> ofNullable = Optional.ofNullable(entityListToDto);
	List<MovieRequestDTO> orElseThrow = ofNullable.orElseThrow(()->new OttResourseNotFound("Movies  not Found"));
		return orElseThrow;
	}
	
	

	public void deleteById(Long id) 
	{
		Movie movie = repo.findById(id).orElseThrow(()->new OttResourseNotFound("Id is not Found"));
		repo.delete(movie);
	}

	public void deleteAll() 
	{
		repo.deleteAll();
	}

}
