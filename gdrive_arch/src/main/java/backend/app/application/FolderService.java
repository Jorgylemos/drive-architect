package backend.app.application;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;

import backend.app.domain.folder.FolderRequestDTO;
import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

@Service
@RequiredArgsConstructor
public class FolderService {

	Logger logger;

	@Value("${aws.bucket.name}")
	private String bucketName;

	private final S3Client s3Client;

	public String createFolder(FolderRequestDTO folder) {

		String folderKey = folder.name().endsWith("/") ? folder.name() : folder.name() + "/";

		try {

			PutObjectRequest objectRequest = PutObjectRequest.builder()
					.bucket(bucketName)
					.key(folderKey)
					.build();

			s3Client.putObject(objectRequest, RequestBody.empty());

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
			return folderKey;
		} catch (Exception e) {
			return null;
		}
	}
}
