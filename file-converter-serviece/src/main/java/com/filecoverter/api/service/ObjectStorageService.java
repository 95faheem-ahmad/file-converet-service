package com.filecoverter.api.service;

import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileLoadDto;

public interface ObjectStorageService {
	
	FileLoadDto loadFile(MultipartFile file);

}
