package backend.app.application;

import java.time.Duration;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import backend.app.domain.folder.exceptions.FileAlreadyExistsException;
import backend.app.domain.folder.files.Files;
import backend.app.domain.folder.files.FilesRequestDTO;
import backend.app.domain.folder.files.FilesResponseDTO;
import backend.app.infra.mapper.FilesMapper;
import backend.app.infra.repositories.FilesRepository;
import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.awscore.presigner.PresignedRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

@Service
@RequiredArgsConstructor
public class FilesService {

	private final FilesMapper filesMapper;
	private final FilesRepository filesRepository;

	private final FolderService folderService;

	private final S3Presigner s3Presigner;

	@Value("${aws.bucket.name}")
	private String bucketName;

	public String createPresignedUrl(String keyName, String mimeType) {
		PutObjectRequest objectRequest = PutObjectRequest.builder()
				.bucket(bucketName)
				.key(keyName)
				.contentType(mimeType)
				.build();

		PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
				.signatureDuration(Duration.ofMinutes(2))
				.putObjectRequest(objectRequest)
				.build();

		PresignedRequest presignedRequest = s3Presigner.presignPutObject(presignRequest);

		return presignedRequest.url().toExternalForm();
	}

	public String createFile(FilesRequestDTO file) {

		Boolean fileExists = filesRepository.existsFilesByFilenameAndFolderId(file.filename(),
				file.folderId());

		if (fileExists) {
			throw new FileAlreadyExistsException("File Already Exists");
		}

		Files newFile = filesMapper.toEntiy(file);
		this.filesRepository.save(newFile);

		String key = this.folderService.resolveFolderPath(file.folderId()) + file.filename();
		return createPresignedUrl(key, file.mimeType());
	}

	public List<FilesResponseDTO> getFiles() {
		return this.filesRepository.findAll()
				.stream()
				.map(file -> this.filesMapper.toDto(file))
				.toList();

	}

}
