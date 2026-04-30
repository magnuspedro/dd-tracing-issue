#!/bin/bash

set -e

QUEUE_URL="http://localhost:4566/000000000000/test-queue"
ASYNC_QUEUE_URL="http://localhost:4566/000000000000/test-queue-async"

echo "Sending message to sync SQS queue..."

aws --endpoint-url=http://localhost:4566 \
    --region us-east-1 \
    sqs send-message \
    --queue-url "$QUEUE_URL" \
    --message-body "test message with trace context"

echo "Sync message sent!"

echo "Sending message to async SQS queue..."

aws --endpoint-url=http://localhost:4566 \
    --region us-east-1 \
    sqs send-message \
    --queue-url "$ASYNC_QUEUE_URL" \
    --message-body "test async message with trace context"

echo "Async message sent! Check logs for trace_id propagation."
