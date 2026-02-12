FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml /app/pom.xml
COPY . /app
RUN mvn -pl risk-gate-service -am package -DskipTests
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/risk-gate-service/target/risk-gate-service-1.0.0.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
