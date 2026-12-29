FROM maven:3.9.8-eclipse-temurin-21 AS build

COPY ./pom.xml /demo-monitoring/pom.xml
WORKDIR /demo-monitoring

COPY ./src/ /demo-monitoring/src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk
WORKDIR /demo-monitoring
COPY --from=build /demo-monitoring/target/demo-monitoring-1.0-SNAPSHOT.jar /demo-monitoring/demo-monitoring.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "demo-monitoring.jar"]
