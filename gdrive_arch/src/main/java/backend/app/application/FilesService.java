package backend.app.application;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import backend.app.domain.folder.exceptions.FileAlreadyExistsException;
import backend.app.domain.folder.files.Files;
import backend.app.domain.folder.files.FilesRequestDTO;
import backend.app.domain.folder.files.FilesResponseDTO;
import backend.app.infra.mapper.FilesMapper;
import backend.app.infra.repositories.FilesRepository;
import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.awscore.presigner.PresignedRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

@Service
@RequiredArgsConstructor
public class FilesService {

	private Logger logger;

	private final FilesMapper filesMapper;
	private final FilesRepository filesRepository;

	public String createFile(FilesRequestDTO file) {

		// try (S3Presigner s3Presigner = S3Presigner.create()) {
		Boolean fileExists = filesRepository.existsFilesByFilenameAndFolderId(file.filename(),
				file.folderId());

		if (fileExists) {
			throw new FileAlreadyExistsException("File Already Exists");
		}

		Files newFile = filesMapper.toEntiy(file);

		this.filesRepository.save(newFile);

		// PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
		// .signatureDuration(Duration.ofMinutes(10))
		// .build();

		// PresignedRequest presignedRequest =
		// s3Presigner.presignPutObject(presignRequest);

		// String myUrl = presignedRequest.url().toString();

		// logger.info("Presigned URL: [{}]", myUrl);
		// logger.info("HTTP method: [{}]", presignedRequest.httpRequest().method());

		// return presignedRequest.url().toExternalForm();
		return file.filename();
		/*
		 * } catch (Exception exception) {
		 * throw exception;
		 * }
		 */
	}

	public List<FilesResponseDTO> getFiles() {
		return this.filesRepository.findAll()
				.stream()
				.map(file -> this.filesMapper.toDto(file))
				.toList();

	}
}
