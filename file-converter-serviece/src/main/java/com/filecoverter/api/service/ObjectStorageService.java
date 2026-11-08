package com.filecoverter.api.service;

import org.springframework.web.multipart.MultipartFile;

public interface ObjectStorageService {
	
	void loadFile(MultipartFile file);

}
