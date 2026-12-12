package com.filecoverter.api.imple;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.hibernate.boot.beanvalidation.GroupsPerOperation.Operation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileLoadDto;
import com.filecoverter.api.dto.FileResponse;
import com.filecoverter.api.entity.ConversionJob;
import com.filecoverter.api.entity.Converstion;
import com.filecoverter.api.entity.FileDetails;
import com.filecoverter.api.entity.FileStatus;
import com.filecoverter.api.entity.JobStatus;
import com.filecoverter.api.exception.ResourceNotFoundException;
import com.filecoverter.api.repository.ConversionJobRepo;
import com.filecoverter.api.repository.FileDetailsRepo;
import com.filecoverter.api.service.FileService;
import com.filecoverter.api.service.ObjectStorageService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FileServiceImplementation implements FileService {

	private final ObjectStorageService objectStorageService;

	private final FileDetailsRepo fileDetailsRepo;

	private final ConversionJobRepo conversionJobRepo;

	private final ModelMapper mapper;

	@Value("${download.path}")
	private String downloadPath;

	@Override
	public FileResponse uploadFile(String convertType, MultipartFile file) {

		System.out.println("convertType = " + convertType);

		validateConvertType(convertType);
		validateFiles(convertType, file);

		FileLoadDto fileLoadDto = objectStorageService.loadFile(file);

		if (ObjectUtils.isEmpty(fileLoadDto)) {
			throw new RuntimeException("File upload failed");
		}

		FileDetails saveFileDetails = storeFileMetaDataInDB(fileLoadDto, convertType, file);

		if (ObjectUtils.isEmpty(saveFileDetails)) {
			throw new RuntimeException("Failed to save file details");
		}

		ConversionJob conversionJob = saveJobOperationDetails(saveFileDetails);

		FileResponse response = mapper.map(saveFileDetails, FileResponse.class);

		response.setConversionJobId(conversionJob.getId().toString());

		return response;
	}

	private ConversionJob saveJobOperationDetails(FileDetails saveFileDetails) {
		ConversionJob conversionJob = ConversionJob.builder().id(UUID.randomUUID())
				.Operation(saveFileDetails.getConvertType()).fileDetailsId(saveFileDetails.getId())
				.downloadPath(downloadPath).jobStatus(JobStatus.QUEUED.name()).build();

		return conversionJobRepo.save(conversionJob);

	}

	private FileDetails storeFileMetaDataInDB(FileLoadDto fileLoadDto, String convertType, MultipartFile file) {
		FileDetails fileDetails = FileDetails.builder().id(UUID.randomUUID())
				.originalFileName(file.getOriginalFilename()).contentType(file.getContentType())
				.sizeBytes(file.getSize()).status(FileStatus.UPLOADING.name())
				// .status(FileStatus.UPLOADING)
				.uploadFileName(fileLoadDto.getUploadFileName()).uploadFilePath(fileLoadDto.getUploadPath())
				.convertType(convertType)
				// .jobStatus(JobStatus.QUEUED.getDeclaringClass())
				.jobStatus(JobStatus.QUEUED.name()).createdAt(LocalDateTime.now()).build();
		return fileDetailsRepo.save(fileDetails);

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
			Converstion.valueOf(convertType);
		}

		catch (IllegalArgumentException ex) {

			throw new IllegalArgumentException("invalid convert type in request");

		}

	}

	@Override
	public FileResponse getUploadFileStatus(UUID fileId) {

		Optional<ConversionJob> byfileDetailsId = conversionJobRepo.findByfileDetailsId(fileId);
		if (byfileDetailsId.isPresent()) {
			ConversionJob conversionJob = byfileDetailsId.get();

			return FileResponse.builder().jobStatus(JobStatus.valueOf(conversionJob.getJobStatus()))
					.conversionJobId(conversionJob.getId().toString()).convertType(conversionJob.getOperation())
					.fileDetailsId(conversionJob.getFileDetailsId().toString()).build();
		}

		throw new ResourceNotFoundException("File id Not found");
	}

	@Override
	public FileDetails fetchDownloadFileStatus(UUID fileId) {
		Optional<FileDetails> fileDetailsById = fileDetailsRepo.findById(fileId);
		if (fileDetailsById.isPresent()) {
			return  fileDetailsById.get();

			//return mapper.map(fileDetails, FileResponse.class);

		}

		throw new ResourceNotFoundException("File id Not found");
	}

}
