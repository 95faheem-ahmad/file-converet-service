package com.filecoverter.api.imple;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileLoadDto;
import com.filecoverter.api.entity.FileDetails;
import com.filecoverter.api.service.ObjectStorageService;

@Service
public class ObjectServiceImpl implements ObjectStorageService {

    @Value("${file.load.path}")
    private String uploadPath;
    
    @Value("${download.path}")
    private String downloadPath;

    @Override
    public FileLoadDto loadFile(MultipartFile file) {

        String originalFileName =
                FilenameUtils.getBaseName(file.getOriginalFilename());

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        String uploadFileName = originalFileName + "-"
                + UUID.randomUUID()
                + "-"
                + timestamp;

        String uploadFileNameWithExtension = uploadFileName
                + "."
                + Objects.requireNonNull(
                        FilenameUtils.getExtension(file.getOriginalFilename()));

        try {

            Path uploadDir = Paths.get(uploadPath)
                    .toAbsolutePath()
                    .normalize();

            Files.createDirectories(uploadDir);

            Path loadFilePath = uploadDir.resolve(uploadFileNameWithExtension);

            long uploaded = Files.copy(
                    file.getInputStream(),
                    loadFilePath);

            if (uploaded > 0) {
                return FileLoadDto.builder()
                        .uploadFileName(uploadFileNameWithExtension)
                        .uploadPath(loadFilePath.toString())
                        .build();
            }

            return null;

        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

	@Override
	public byte[] downloadFile(FileDetails fileDetails) {
		
		try {

            Path uploadDir = Paths.get(downloadPath)
                    .toAbsolutePath()
                    .normalize();

            Files.createDirectories(uploadDir);

            Path loadFilePath = uploadDir.resolve(fileDetails.getDownloadFileName());

           java.io.InputStream ios=new FileInputStream(loadFilePath.toString());
           
           return StreamUtils.copyToByteArray(ios);

           

        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
	}
}