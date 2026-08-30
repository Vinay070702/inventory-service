# --- Stage 1: Build Stage ---
FROM maven:3.9-eclipse-temurin-25 AS builder
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

# --- Stage 2: Production Run Stage ---
FROM eclipse-temurin:25-jre AS runner
WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 3003

ENTRYPOINT ["java", "-jar", "app.jar"]