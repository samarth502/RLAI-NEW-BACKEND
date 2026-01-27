# Step 1: Use Eclipse Temurin as a parent image (for OpenJDK)
FROM eclipse-temurin:17-jdk

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the JAR file from the local machine into the container
COPY target/IALR-0.0.1-SNAPSHOT.jar /app/IALR-0.0.1-SNAPSHOT.jar

# Step 4: Expose port 8080 (Spring Boot runs on port 8080 by default)
EXPOSE 8080

# Step 5: Run the JAR file when the container starts
ENTRYPOINT ["java", "-jar", "/app/IALR-0.0.1-SNAPSHOT.jar"]
