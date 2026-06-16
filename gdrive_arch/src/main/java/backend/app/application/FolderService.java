package backend.app.application;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import backend.app.domain.folder.Folder;
import backend.app.domain.folder.FolderRequestDTO;
import backend.app.domain.folder.FolderResponseDTO;
import backend.app.domain.folder.exceptions.FolderAlreadyExistsException;
import backend.app.infra.mapper.FolderMapper;
import backend.app.infra.repositories.FolderRepository;
import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
@RequiredArgsConstructor
public class FolderService {

	// Logger logger;

	@Value("${aws.bucket.name}")
	private String bucketName;

	private final FolderMapper folderMapper;
	private final FolderRepository folderRepository;
	private final S3Client s3Client;

	private Folder newFolder;

	String parentPrefix = "";

	public String createFolder(FolderRequestDTO folder) {

		Boolean alreadyExists = folder.parentId() != null
			? this.folderRepositoryfolder.id())
			: this.folderRepository.existsFolderByNameAndParentId(folder.name(), folder.id())

		if (folderRepository.findByName(folder.name()).isPresent()) {
			throw new FolderAlreadyExistsException("Folder Already Exists");
		}

		String folderKey = folder.name().endsWith("/") ? folder.name() : folder.name() + "/";

		PutObjectRequest objectRequest = PutObjectRequest.builder()
				.bucket(this.bucketName)
				.key(folderKey)
				.build();

		s3Client.putObject(objectRequest, RequestBody.empty());

		if (folder.parentId() != null) {


			// this.newFolder = folderMapper.toEntity(folder);
			// this.newFolder.setParentId(folder.parentId());
		} else {
			this.newFolder = folderMapper.toEntity(folder);
		}

		folderRepository.save(this.newFolder);

		return folder.name();
	}

	public String updateFolder(FolderRequestDTO data) {

		Boolean alreadyExists = this.folderRepository.existsFolderByNameAndParentId(data.name(),
				data.parentId(),
				data.id());

		if (alreadyExists) {
			throw new FolderAlreadyExistsException("Folder already exists");
		}

		Folder folder = this.folderRepository.findById(data.id())
				.orElseThrow(() -> new RuntimeException("Folder Not Found"));

		folder.setName(data.name());

		this.folderRepository.save(folder);

		return folder.getName();

	}

	public List<FolderResponseDTO> listAllFolders() {
		return this.folderRepository.findAll()
				.stream()
				.map((folder) -> this.folderMapper.toDto(folder))
				.toList();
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
