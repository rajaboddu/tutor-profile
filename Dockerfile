# syntax=docker/dockerfile:1

########################################
# Build stage
########################################
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Copy wrapper + POM first so dependency resolution is cached in its own layer
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw -B dependency:go-offline

COPY src ./src
RUN ./mvnw -B clean package -DskipTests

########################################
# Runtime stage
########################################
FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app

RUN groupadd -r spring && useradd -r -g spring spring
COPY --from=build /app/target/*.jar app.jar
USER spring:spring

ENV JAVA_OPTS=""
# No server.port is set in application.yml for this service (it's pulled from
# the config server at runtime). 8080 is Spring Boot's default — update this
# (and the HEALTHCHECK below) if the config repo overrides it.
EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=5s --start-period=45s --retries=3 \
    CMD bash -c 'echo > /dev/tcp/127.0.0.1/8080' || exit 1

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
