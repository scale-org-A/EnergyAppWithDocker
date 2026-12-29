FROM maven:3.9.8-eclipse-temurin-21 AS build

WORKDIR /simulator
COPY ./pom.xml /simulator/pom.xml
COPY ./src /simulator/src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk
WORKDIR /simulator

COPY --from=build /simulator/target/simulator-1.0-SNAPSHOT.jar /simulator/simulator.jar
COPY ./src/main/resources/application.properties /simulator/application.properties

CMD ["java", "-jar", "simulator.jar"]
