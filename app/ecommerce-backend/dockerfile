# Base Image
FROM eclipse-temurin:21-jre

# Working directory inside container
WORKDIR /app

# Copy JAR into container
COPY target/ecommerce-backend-0.0.1-SNAPSHOT.jar app.jar

# Application Port
EXPOSE 8080

# Start the application
ENTRYPOINT ["java","-jar","app.jar"]
