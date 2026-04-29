package br.com.magnus.sqs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class ErrorHandler implements io.awspring.cloud.sqs.listener.errorhandler.ErrorHandler<String> {

    private static final Logger log = LoggerFactory.getLogger(ErrorHandler.class);

    @Override
    public void handle(Message<String> message, Throwable t) {
        log.error("Error processing message: {}", message, t);
    }
}
