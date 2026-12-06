package com.filecoverter.api.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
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
import com.filecoverter.api.service.FileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {

	private final FileService fileService;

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

		
		
	

}
