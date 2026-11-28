package com.filecoverter.api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileResponse;

@Service
public interface FileService {

	FileResponse uploadFile(String convertType, MultipartFile file);

}
