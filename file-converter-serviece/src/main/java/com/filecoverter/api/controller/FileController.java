package com.filecoverter.api.controller;

import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.ApiResponse;
import com.filecoverter.api.dto.FileResponse;
import com.filecoverter.api.entity.FileDetails;
import com.filecoverter.api.entity.JobStatus;
import com.filecoverter.api.service.FileService;
import com.filecoverter.api.service.ObjectStorageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {

	private final FileService fileService;
	
	private final ObjectStorageService objectStorageService;

	@PostMapping("/file-service")
	public ResponseEntity<?> uploadFile(@RequestParam("convertType") String convertType,
			@RequestParam("file") MultipartFile file) {

		FileResponse fileResponse = fileService.uploadFile(convertType, file);
		return new ResponseEntity<>(ApiResponse.success(fileResponse),HttpStatus.CREATED);
		//return ResponseEntity.status(HttpStatus.CREATED).body(fileService.uploadFile(convertType, file));
	}
	
	@GetMapping("/{fileId}/status")
	public ResponseEntity<ApiResponse> getUploadFileStatus(@PathVariable("fileId") UUID fileId) {
	    FileResponse uploadFileStatus = fileService.getUploadFileStatus(fileId);
	    return ResponseEntity.ok(ApiResponse.success("fetched success", uploadFileStatus));
	}

		
		@GetMapping("/{fileId}/download")
	public ResponseEntity<?>downloadeFile(@PathVariable("fileId") UUID fileId){
		 FileDetails fileResponse = fileService.fetchDownloadFileStatus(fileId);
		if(fileResponse.getJobStatus().equals(JobStatus.COMPLETED.name())) {
			
			byte[] byteFile = objectStorageService.downloadFile(fileResponse);
			
			String convertedFileName = FilenameUtils.getBaseName(fileResponse.getOriginalFileName()).concat(".pdf");
			String contentType = getContentType(convertedFileName);
			HttpHeaders header=new HttpHeaders();
			header.setContentType(MediaType.parseMediaType(contentType));
			header.setContentDispositionFormData("attachment", convertedFileName);
			return ResponseEntity.ok().headers(header).body(byteFile);
			
			
		}
		else {
			return new ResponseEntity<>(ApiResponse.success("file conversion Processiong !!",null),HttpStatus.ACCEPTED);
		}
		
		
	}
	
	public String getContentType(String fileResponse) {
		String extension = FilenameUtils.getExtension(fileResponse);
		
		switch(extension) {
		
		case "pdf":
			return "application/pdf";
			
		case "xlsx":
			return "application/vnd.openxmlformats-officedocument.spreadsheettml.sheet";
			
		case "txt":
			return "txt/plan";
			
		case "png":
			return "image/png";
			
		case "jpeg":
			return "image/jpeg";
		}
		return "application/octet-stream";
	}

}
