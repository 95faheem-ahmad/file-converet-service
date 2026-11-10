package com.filecoverter.api.imple;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.filecoverter.api.dto.FileLoadDto;
import com.filecoverter.api.service.ObjectStorageService;

@Service
public class ObjectServiceImpl implements ObjectStorageService {

	@Value("${file.load.path}")
	private String uploadPath;

	@Override
	public FileLoadDto loadFile(MultipartFile file) {

		String originalFileName = FilenameUtils.getBaseName(file.getOriginalFilename());

		String uploadFileName = originalFileName.concat("-").concat(UUID.randomUUID().toString())
				.concat(LocalDateTime.now().toString());

		String uploadFileNameWithExtension = uploadFileName
				.concat(Objects.requireNonNull(FilenameUtils.getExtension(file.getOriginalFilename())));

		File file1 = new File(uploadPath);

		if (!file1.exists()) {
			file1.mkdir();
		}

		String loadFilePath = uploadPath.concat(uploadFileNameWithExtension);
		try {
			long upload = Files.copy(file.getInputStream(), Paths.get(loadFilePath));
			if(upload!=0) {
				return FileLoadDto.builder().uploadFileName(uploadFileNameWithExtension)
						.uploadPath(uploadFileNameWithExtension).build();
			}
          return null;
		} catch (IOException e) {

			throw new RuntimeException(e);
		}

	}

}
