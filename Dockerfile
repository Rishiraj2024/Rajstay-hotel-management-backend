# ===================================================================
# Multi-Stage Dockerfile for LuxuryStay Spring Boot Backend (Java 21)
# Optimized for Render.com & Railway Deployment
# ===================================================================

# -------------------------------------------------------------------
# Stage 1: Build Jar File using Maven
# -------------------------------------------------------------------
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Copy pom.xml and source code
COPY pom.xml .
COPY src ./src

# Package application (skipping unit tests for fast build)
RUN mvn clean package -DskipTests

# -------------------------------------------------------------------
# Stage 2: Minimal Runtime Environment (JRE 21)
# -------------------------------------------------------------------
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Create uploads directory for file storage
RUN mkdir -p ./uploads

# Copy built jar from build stage
COPY --from=build /app/target/luxurystay-backend-1.0.0.jar app.jar

# Expose Spring Boot port
EXPOSE 8080

# Environment variables default
ENV PORT=8080

# Run Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
