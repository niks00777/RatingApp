# Use a lightweight OpenJDK 17 base image
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the Spring Boot JAR file
COPY target/UserService-0.0.1-SNAPSHOT.jar app.jar

# Copy the wait-for-it.sh script
COPY wait-for-it.sh .

# Make the script executable
RUN chmod +x wait-for-it.sh

# Expose the Spring Boot port
EXPOSE 8081

# Wait for MySQL (mysql:3306), then start the app
ENTRYPOINT ["sh", "-c", "echo 'Waiting for MySQL...'; ./wait-for-it.sh mysql:3306 -- java -jar app.jar"]
