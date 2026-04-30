package br.com.magnus.sqs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class AsyncErrorHandler implements io.awspring.cloud.sqs.listener.errorhandler.AsyncErrorHandler<String> {

    private static final Logger log = LoggerFactory.getLogger(AsyncErrorHandler.class);

    @Override
    public CompletableFuture<Void> handle(Message<String> message, Throwable t) {
        log.error("Async error processing message: {}", message, t);
        return CompletableFuture.completedFuture(null);
    }
}

