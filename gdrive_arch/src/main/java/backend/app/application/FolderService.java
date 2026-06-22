package backend.app.application;

import java.util.List;
import java.util.UUID;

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

	public String createFolder(FolderRequestDTO folder) {

		Boolean alreadyExists = folder.parentId() != null
				? this.folderRepository.existsFolderByName(folder.name(), folder.parentId())
				: this.folderRepository.existsRootFolderByName(folder.name(), folder.ownerId());

		if (alreadyExists) {
			throw new FolderAlreadyExistsException("Folder Already Exists");
		}

		String folderKey = folder.parentId() != null
				? resolveFolderPath(folder.parentId()) + folder.name() + "/"
				: folder.name() + "/";

		PutObjectRequest objectRequest = PutObjectRequest.builder()
				.bucket(this.bucketName)
				.key(folderKey)
				.build();

		s3Client.putObject(objectRequest, RequestBody.empty());

		Folder newFolder = this.folderMapper.toEntity(folder);

		folderRepository.save(newFolder);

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

	public String resolveFolderPath(UUID folderId) {

		Folder folder = this.folderRepository.findById(folderId)
				.orElseThrow(() -> new RuntimeException("Folder Not Found"));

		if (folder.getParentId() != null) {
			Folder parent = this.folderRepository.findById(folder.getParentId())
					.orElseThrow(() -> new RuntimeException("Parent Folder Not Found"));

			return parent.getName() + "/" + folder.getName() + "/";
		}

		return folder.getName() + "/";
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
