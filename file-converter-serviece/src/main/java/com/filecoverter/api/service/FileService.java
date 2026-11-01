package com.filecoverter.api.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

	void uploadFile(String convertType, MultipartFile file);

}
