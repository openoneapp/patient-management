# ----------
# Builder stage: compile and package the Spring Boot app using the Gradle wrapper.
# Multi-stage builds keep the final image small by copying only the built artifact.
# ----------
FROM gradle:8.4-jdk21 AS builder

# Set the working directory inside the builder container.
WORKDIR /home/gradle/project

# Ensure the Gradle wrapper is executable (useful when copying from Windows hosts).
RUN chmod +x gradlew || true

# Copy wrapper and Gradle configuration first to leverage Docker layer caching
# for dependency resolution (faster rebuilds when sources change but deps don't).
COPY gradlew .
COPY gradle gradle
COPY settings.gradle .
COPY build.gradle .

# Download dependencies and show Gradle version (this also caches dependencies).
RUN ./gradlew --no-daemon --version

# Copy the application source code into the image.
COPY src ./src

# Build the application and produce an executable jar (Spring Boot creates bootJar).
# Use --no-daemon so the build runs reliably in container environments.
RUN ./gradlew clean bootJar --no-daemon


# ----------
# Runtime stage: small runtime image that only contains the JAR and a JRE.
# ----------
FROM eclipse-temurin:21-jre AS runtime

# Create and switch to a non-root working directory for the runtime image.
WORKDIR /app

# Copy the built jar from the builder stage into the runtime image.
# The wildcard picks up the produced jar regardless of full name/version.
COPY --from=builder /home/gradle/project/build/libs/*.jar /app/app.jar

# Expose the port the Spring Boot app listens on (default 8080).
EXPOSE 4001
EXPOSE 9001

# Use a sensible default entrypoint to start the Spring Boot application.
ENTRYPOINT ["java", "-jar", "/app/app.jar"]