package com.filecoverter.api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filecoverter.api.entity.FileDetails;

public interface FileDetailsRepo extends JpaRepository <FileDetails,UUID> {

}
