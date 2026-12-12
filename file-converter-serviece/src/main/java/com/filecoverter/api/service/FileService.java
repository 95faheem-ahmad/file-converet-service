package com.filecoverter.api.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileResponse;
import com.filecoverter.api.entity.FileDetails;

@Service
public interface FileService {

	FileResponse uploadFile(String convertType, MultipartFile file);

	FileResponse getUploadFileStatus(UUID fileId);

	FileDetails fetchDownloadFileStatus(UUID fileId);

}
