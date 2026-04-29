# SQS Trace Reproduction

Spring Boot app with Datadog distributed tracing via SQS.

## Run

```bash
export DD_API_KEY=your-key-here
docker compose up --build
```

## Send Test Message

```bash
./send-message.sh
```

Or with awscli:
```bash
aws --region us-east-1 --endpoint-url=http://localhost:4566 sqs send-message \
  --queue-url http://localhost:4566/000000000000/test-queue \
  --message-body "Hello"
```
