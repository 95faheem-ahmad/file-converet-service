package com.filecoverter.api.imple;

import java.time.LocalDateTime;
import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.hibernate.boot.beanvalidation.GroupsPerOperation.Operation;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileLoadDto;
import com.filecoverter.api.entity.Converstion;
import com.filecoverter.api.entity.FileDetails;
import com.filecoverter.api.entity.FileStatus;
import com.filecoverter.api.entity.JobStatus;
import com.filecoverter.api.service.FileService;
import com.filecoverter.api.service.ObjectStorageService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FileServiceImplementation implements FileService {

	private final ObjectStorageService objectStorageService;

	@Override
	public void uploadFile(String convertType, MultipartFile file) {

		// validate convertType

		validateConvertType(convertType);

		// validate file

		validateFiles(convertType, file);

		// file upload in local

		FileLoadDto fileLoadDto = objectStorageService.loadFile(file);

		// store file metadata in DB
		storeFileMetaDataInDB(fileLoadDto,convertType,file);

		// save job details in conversion_job table

	}

	private void storeFileMetaDataInDB(FileLoadDto fileLoadDto, String convertType, MultipartFile file) {
		FileDetails.builder()
		.id(UUID.randomUUID())
		.originalFileName(file.getOriginalFilename())
		.contentType(file.getContentType())
		.sizeBytes(file.getSize())
		.status(FileStatus.UPLOADING)
		.uploadFileName(fileLoadDto.getUploadFileName())
		.jobStatus(JobStatus.QUEUED)
		.createdAt(LocalDateTime.now())
		
		.build();
		
	}

	private void validateFiles(String convertType, MultipartFile file) {

		if (file.isEmpty()) {

			throw new IllegalArgumentException("Please upload file");

		}
		Converstion operation = Converstion.valueOf(convertType);

		boolean supported = operation.isSupported(FilenameUtils.getExtension(file.getOriginalFilename()));

		if (!supported) {

			throw new IllegalArgumentException("Invalid file type");
		}

		// validate file extension

	}

	private void validateConvertType(String convertType) {
		try {
			Operation.valueOf(convertType);
		}

		catch (IllegalArgumentException ex) {

			throw new IllegalArgumentException("invalid convert type in request");

		}

	}

}
