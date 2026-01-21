package com.hobartgram.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;

import java.net.URI;

@Configuration
@ConditionalOnProperty(name = "aws.s3.enabled", havingValue = "true", matchIfMissing = false)
public class S3Config {

	@Value("${aws.s3.access-key}")
	private String accessKey;

	@Value("${aws.s3.secret-key}")
	private String secretKey;

	@Value("${aws.s3.region:us-east-1}")
	private String region;

	// Optional (use for LocalStack/minio). Leave empty for real AWS.
	@Value("${aws.s3.endpoint:}")
	private String endpoint;

	@Value("${aws.s3.path-style-enabled:true}")
	private boolean pathStyleEnabled;

	@Bean
	public S3Client s3Client() {
		var creds = AwsBasicCredentials.create(accessKey, secretKey);

		var s3Cfg = S3Configuration.builder()
			.pathStyleAccessEnabled(pathStyleEnabled)
			.build();

		var builder = S3Client.builder()
			.region(Region.of(region))
			.credentialsProvider(StaticCredentialsProvider.create(creds))
			.serviceConfiguration(s3Cfg);

		// Only apply endpointOverride if you actually provided one (e.g., http://localhost:4566)
		if (endpoint != null && !endpoint.isBlank()) {
			// Must include scheme (http:// or https://)
			builder = builder.endpointOverride(URI.create(endpoint.trim()));
		}

		return builder.build();
	}
}
