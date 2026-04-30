package br.com.magnus.sqs;

import io.awspring.cloud.sqs.config.SqsBootstrapConfiguration;
import io.awspring.cloud.sqs.config.SqsMessageListenerContainerFactory;
import io.awspring.cloud.sqs.listener.acknowledgement.handler.AcknowledgementMode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;


@Configuration
@Import(SqsBootstrapConfiguration.class)
public class SqsConfig {

    @Value("${localstack.endpoint}")
    private String localstackEndpoint;

    @Value("${spring.cloud.aws.region}")
    private String region;

    @Bean
    @Primary
    public SqsAsyncClient sqsAsyncClientLocal() {
        return SqsAsyncClient.builder()
                .endpointOverride(java.net.URI.create(localstackEndpoint))
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create("test", "test")))
                .region(Region.of(region))
                .build();
    }

    @Bean
    public SqsMessageListenerContainerFactory<String> sqsListenerContainerFactory(
            SqsAsyncClient sqsAsyncClient,
            ErrorHandler errorHandler) {

        SqsMessageListenerContainerFactory<String> factory = new SqsMessageListenerContainerFactory<>();
        factory.setSqsAsyncClient(sqsAsyncClient);
        factory.configure(options -> options.acknowledgementMode(AcknowledgementMode.ALWAYS));
        factory.setErrorHandler(errorHandler);
        return factory;
    }

    @Bean
    public SqsMessageListenerContainerFactory<String> sqsAsyncListenerContainerFactory(
            SqsAsyncClient sqsAsyncClient,
            AsyncErrorHandler asyncErrorHandler) {

        SqsMessageListenerContainerFactory<String> factory = new SqsMessageListenerContainerFactory<>();
        factory.setSqsAsyncClient(sqsAsyncClient);
        factory.configure(options -> options.acknowledgementMode(AcknowledgementMode.ALWAYS));
        factory.setErrorHandler(asyncErrorHandler);
        return factory;
    }
}
