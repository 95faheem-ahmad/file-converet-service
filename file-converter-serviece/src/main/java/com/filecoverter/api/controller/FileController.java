package com.filecoverter.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.service.FileService;

@RestController
@RequestMapping("/api/v1/files")
public class FileController {
	
	private FileService fileService;
	
	public ResponseEntity<?>uploadFile(@RequestParam String convertType,@RequestParam MultipartFile file){
		
		 fileService.uploadFile(convertType,file);
		 return null;
		
	}
	

}
