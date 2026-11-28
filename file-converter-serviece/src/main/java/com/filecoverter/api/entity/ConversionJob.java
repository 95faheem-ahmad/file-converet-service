package com.filecoverter.api.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConversionJob {

	@Id
	private UUID id;

	@Column(nullable = false)
	private String Operation;

	@Column(nullable = false)
	private UUID fileDetailsId;

	@Column(nullable = false)
	private String downloadPath;

	@Column(nullable = false)
	private JobStatus jobStatus;
	
	private int attempt;

	private String errorCode;

	private LocalDateTime startedAt;

	private LocalDateTime completedAt;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getOperation() {
		return Operation;
	}

	public void setOperation(String operation) {
		Operation = operation;
	}

	public UUID getFileDetailsId() {
		return fileDetailsId;
	}

	public void setFileDetailsId(UUID fileDetailsId) {
		this.fileDetailsId = fileDetailsId;
	}

	public String getDownloadPath() {
		return downloadPath;
	}

	public void setDownloadPath(String downloadPath) {
		this.downloadPath = downloadPath;
	}

	public int getAttempt() {
		return attempt;
	}

	public void setAttempt(int attempt) {
		this.attempt = attempt;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public LocalDateTime getStartedAt() {
		return startedAt;
	}

	public void setStartedAt(LocalDateTime startedAt) {
		this.startedAt = startedAt;
	}

	public LocalDateTime getCompletedAt() {
		return completedAt;
	}

	public void setCompletedAt(LocalDateTime completedAt) {
		this.completedAt = completedAt;
	}

}
