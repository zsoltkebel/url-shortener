FROM eclipse-temurin:21-jre

# Copy the Gradle installDist output
COPY app/build/install/app /app

WORKDIR /app

EXPOSE 8080

# Run the startup script
CMD ["bin/app"]