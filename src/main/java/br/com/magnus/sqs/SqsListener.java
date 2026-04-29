package br.com.magnus.sqs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class SqsListener {

    private static final Logger log = LoggerFactory.getLogger(SqsListener.class);

    @io.awspring.cloud.sqs.annotation.SqsListener(
        value = "test-queue",
        factory = "sqsListenerContainerFactory"
    )
    public void listen(Message<String> message) {
        log.info("Received message: {}", message.getPayload());
        throw new RuntimeException("Simulated processing failure");
    }
}
