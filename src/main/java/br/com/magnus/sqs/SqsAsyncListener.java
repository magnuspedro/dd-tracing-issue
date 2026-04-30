package br.com.magnus.sqs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class SqsAsyncListener {

    private static final Logger log = LoggerFactory.getLogger(SqsAsyncListener.class);

    @io.awspring.cloud.sqs.annotation.SqsListener(
        value = "test-queue-async",
        factory = "sqsAsyncListenerContainerFactory"
    )
    public CompletableFuture<Void> listenAsync(Message<String> message) {
        log.info("Async listener received message: {}", message.getPayload());
        throw new RuntimeException("Simulated async processing failure");
    }
}

