FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn package -DskipTests

FROM eclipse-temurin:25
WORKDIR /app
RUN apt-get update && apt-get install -y curl && rm -rf /var/lib/apt/lists/*

COPY --from=build /app/target/datadog-trace-repro-0.0.1-SNAPSHOT.jar app.jar

# Download Datadog Java Agent
RUN DD_AGENT_VERSION="1.61.1" && \
    curl -L -o dd-java-agent.jar \
    "https://github.com/DataDog/dd-trace-java/releases/download/v$DD_AGENT_VERSION/dd-java-agent.jar"


# Inject DD_API_KEY at runtime via env
ENV DD_SERVICE_NAME=datadog-trace-repro
ENV DD_ENV=dev
ENV DD_LOGS_INJECTION=true
ENV DD_TRACE_SAMPLE_RATE=1
ENV DD_SITE=datadoghq.com
ENV DD_AGENT_HOST=datadog-agent
ENV DD_TRACE_AGENT_PORT=8126

ENTRYPOINT ["java", "-javaagent:dd-java-agent.jar", "-jar", "app.jar"]
