package com.filecoverter.api.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.filecoverter.api.entity.FileStatus;
import com.filecoverter.api.entity.JobStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FileResponse {

	private UUID id;

	private String originalFileName;

	private String uploadFileName;

	private String uploadFilePath;

	private JobStatus jobStatus;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;
	
	private String conversionJobId;
	
	private String convertType;
	
	private String fileDetailsId;

}
