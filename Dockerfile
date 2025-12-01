# Build stage
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /build

# Copy gradle files
COPY gradle ./gradle
COPY gradlew gradlew.bat gradle.properties settings.gradle.kts ./

# Copy app source
COPY app ./app

# Build the distribution
RUN ./gradlew installDist

# Runtime stage
FROM eclipse-temurin:21-jre

# Copy the built distribution from builder stage
COPY --from=builder /build/app/build/install/app /app

WORKDIR /app

EXPOSE 8080

# Run the distribution start script
CMD ["/app/bin/app"]