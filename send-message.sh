#!/bin/bash

set -e

QUEUE_URL="http://localhost:4566/000000000000/test-queue"

echo "Sending message to SQS queue..."

aws --endpoint-url=http://localhost:4566 \
    --region us-east-1 \
    sqs send-message \
    --queue-url "$QUEUE_URL" \
    --message-body "test message with trace context"

echo "Message sent! Check logs for trace_id propagation."
