package com.filecoverter.api.imple;

import org.hibernate.boot.beanvalidation.GroupsPerOperation.Operation;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.service.FileService;

public class FileServiceImplementation implements FileService {

	@Override
	public void uploadFile(String convertType, MultipartFile file) {

		// validate convertType

		validateConvertType(convertType);

		// validate file

		validateFiles(convertType, file);

		// store file metadata in DB

		// save job details in conversion_job table

	}

	private void validateFiles(String convertType,MultipartFile file) {

		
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
