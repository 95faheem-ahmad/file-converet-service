package com.filecoverter.api.imple;

import org.apache.commons.io.FilenameUtils;
import org.hibernate.boot.beanvalidation.GroupsPerOperation.Operation;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.entity.Converstion;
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

		// store file metadata in DB

		// save job details in conversion_job table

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
