package com.filecoverter.api.service;

import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileLoadDto;
import com.filecoverter.api.entity.FileDetails;

public interface ObjectStorageService {
	
	FileLoadDto loadFile(MultipartFile file);

	 byte[] downloadFile(FileDetails fileDetails);

}
