# ---- Stage 1: build the jar ----
# A "multi-stage build": this first stage has the full Maven+JDK toolchain,
# but none of that ends up in the final image - only the built .jar does.
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline          # cache dependencies in their own Docker layer
COPY src ./src
RUN mvn clean package -DskipTests

# ---- Stage 2: run it ----
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]