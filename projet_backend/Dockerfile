# =============================================
# Stage 1 : Build du JAR avec Maven
# =============================================
FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copier pom.xml en premier pour profiter du cache Maven
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source et builder
COPY src ./src
RUN mvn clean package -DskipTests

# =============================================
# Stage 2 : Image légère pour exécuter le JAR
# =============================================
FROM eclipse-temurin:17-jre-alpine AS production

WORKDIR /app

# Copier le JAR buildé
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]