package com.ott.netflix.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ott.netflix.DTO.ContentTypeRequestDTO;
import com.ott.netflix.entity.ContentType;
import com.ott.netflix.exception.OttResourseNotFound;
import com.ott.netflix.repository.ContentTypeRepository;

@Service
public class ContentTypeService {

	@Autowired
	private ContentTypeRepository contentRepo;

	public String saveContent(ContentTypeRequestDTO content) {

		ContentType contentType=new ContentType();
		contentType.setType(content.getType());

		ContentType save = contentRepo.save(contentType);
		return save.getType()+" is save";
	}

	public String updateContent(Long id,ContentTypeRequestDTO content) {

		 ContentType contentType = contentRepo.findById(id).orElseThrow(()->new OttResourseNotFound("Id is not found"));
		 
		 contentType.setType(content.getType());
		 ContentType save = contentRepo.save(contentType);
		 return save.getType()+" is update";
	}
	
	public String deleteContent(Long id) {

		 ContentType contentType = contentRepo.findById(id).orElseThrow(()->new OttResourseNotFound("Id is not found"));
		 
		
		 contentRepo.delete(contentType);
		 return contentType.getType()+" is Deleted";
	}
	
	
	public List<ContentTypeRequestDTO> contentTypeshow() {

		List<ContentType> all = contentRepo.findAll();
		List<ContentTypeRequestDTO> list = new ArrayList<>();
		
		for(ContentType val:all) {
			ContentTypeRequestDTO dto=new ContentTypeRequestDTO();
			BeanUtils.copyProperties(val, dto);
			list.add(dto);
		}
		
		 return list;
	}


}
