package com.filecoverter.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filecoverter.api.entity.ConversionJob;

public interface ConversionJobRepo extends JpaRepository<ConversionJob,String> {

}
