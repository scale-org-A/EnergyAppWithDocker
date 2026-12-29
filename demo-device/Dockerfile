FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /demo-device

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk
WORKDIR /demo-device

COPY --from=build /demo-device/target/demo-device-1.0-SNAPSHOT.jar demo-device.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "demo-device.jar"]
