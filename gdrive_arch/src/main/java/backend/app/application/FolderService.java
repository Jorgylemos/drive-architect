package backend.app.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Optional;

import org.slf4j.Logger;

import backend.app.domain.folder.Folder;
import backend.app.domain.folder.FolderRequestDTO;
import backend.app.domain.folder.exceptions.FolderAlreadyExistsException;
import backend.app.infra.mapper.FolderMapper;
import backend.app.infra.repositrories.FolderRepository;
import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
@RequiredArgsConstructor
public class FolderService {

	Logger logger;

	@Value("${aws.bucket.name}")
	private String bucketName;

	@Autowired
	private FolderMapper folderMapper;

	private final FolderRepository folderRepository;
	private final S3Client s3Client;

	private Folder newFolder;

	public String createFolder(FolderRequestDTO folder) {

		if (folderRepository.findByName(folder.name()).isPresent()) {
			throw new FolderAlreadyExistsException("Folder Already Exists");
		}

		String folderKey = folder.name().endsWith("/") ? folder.name() : folder.name() + "/";

		PutObjectRequest objectRequest = PutObjectRequest.builder()
				.bucket(bucketName)
				.key(folderKey)
				.build();

		s3Client.putObject(objectRequest, RequestBody.empty());

		if (folder.parentId() != null) {
			this.newFolder = folderMapper.toEntity(folder);
			this.newFolder.setParentId(folder.id());
		} else {
			this.newFolder = folderMapper.toEntity(folder);
		}

		folderRepository.save(this.newFolder);

		return folder.name();
	}
}

/*
 * TODO:create Presigned Request Link
 *
 * try (S3Presigner presigner = S3Presigner.create()) {
 * 
 * PutObjectPresignRequest presignRequest = PutObjectPresignRequest
 * .builder()
 * .signatureDuration(Duration.ofMinutes(10))
 * .putObjectRequest(objectRequest)
 * .build();
 * 
 * PresignedPutObjectRequest presignedRequest =
 * presigner.presignPutObject(presignRequest);
 * 
 * String myUrl = presignedRequest.url().toString();
 * 
 * logger.info("Presigned URL: [{}]", myUrl);
 * logger.info("HTTP method: [{}]", presignedRequest.httpRequest().method());
 * 
 * return presignedRequest.url().toExternalForm();
 */
