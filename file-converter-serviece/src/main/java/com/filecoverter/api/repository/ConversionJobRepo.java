package com.filecoverter.api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filecoverter.api.entity.ConversionJob;

public interface ConversionJobRepo extends JpaRepository<ConversionJob,UUID> {

	Optional<ConversionJob> findByfileDetailsId(UUID fileId);

	

	

}
