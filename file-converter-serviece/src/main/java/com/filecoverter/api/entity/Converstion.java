package com.filecoverter.api.entity;

import java.util.Set;

public enum Converstion {

	JPG_TO_PDF(Set.of("jpg", "jpeg", "png")), EXCEL_TO_PDF(Set.of("XLSX", "XLS"));

	private final Set<String> allowedExtension;

	Converstion(Set<String> allowedExtension) {
		this.allowedExtension = allowedExtension;
	}

	public boolean isSupported(String extension) {
		if (extension == null)
			return false;
		return allowedExtension.contains(extension.trim().toLowerCase());
	}

}
