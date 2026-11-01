package com.filecoverter.api.entity;

import java.util.Set;

public enum Converstion {

	JPG_TO_PDF(Set.of("jpg","jpeg","png"));
	
	private final Set<String>allowedExtension;

	Converstion(Set<String> allowedExtension) {
		this.allowedExtension=allowedExtension;
	}
	
	boolean support(String extension) {
		return allowedExtension.contains(extension); 
	}
}
