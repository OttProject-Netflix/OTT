package com.ott.netflix.DTO;

import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.ott.netflix.exception.OttResourseNotFound;


@Component
public class FileSave {

	
	public String saveFile(MultipartFile file, String folder)  {
		if (file == null || file.isEmpty()) {
	        throw new OttResourseNotFound("Uploaded file is empty");
	    }
		try {	
          String directary="C:\\Users\\Shubham Kr\\Desktop\\RealTime_Project\\NetFlix"+folder;//upload/image or upload/ved
			
			Files.createDirectories(Path.of(directary));
			
			String filename=System.currentTimeMillis()+"_"+file.getOriginalFilename();
			
			Path path = Path.of(directary, filename);//upload/image/raj12345
			
            file.transferTo(path.toFile());

            return "/"+folder+"/"+filename;
		} 
		catch (Throwable e) {
			e.printStackTrace();
		  throw new OttResourseNotFound("file is not save");
		}	
	}
	

}