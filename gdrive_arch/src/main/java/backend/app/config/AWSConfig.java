package backend.app.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3ClientBuilder;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Configuration
public class AWSConfig {

	@Value("${aws.region}")
	private String region;

	@Value("${aws.accessKey}")
	private String acessKeyId;

	@Value("${aws.secretKey}")
	private String secretAccessKey;

	@Bean
	public S3Client createS3Instance() {
		S3ClientBuilder builder = S3Client.builder()
				.region(Region.of(region));

		if (this.acessKeyId != null && !this.acessKeyId.isEmpty() && this.secretAccessKey != null
				&& !this.secretAccessKey.isEmpty()) {
			builder.credentialsProvider(StaticCredentialsProvider
					.create(AwsBasicCredentials.create(acessKeyId, secretAccessKey)));
		}

		return builder.build();
	}

	@Bean
	public S3Presigner s3Presigner() {

		AwsBasicCredentials credentials = AwsBasicCredentials.create(acessKeyId, secretAccessKey);

		return S3Presigner.builder()
				.region(Region.of(region))
				.credentialsProvider(StaticCredentialsProvider.create(credentials))
				.build();
	}
}
