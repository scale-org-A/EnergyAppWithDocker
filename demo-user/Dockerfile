FROM maven:3.9.8-eclipse-temurin-21 AS build

COPY ./pom.xml /demo-user/pom.xml
WORKDIR /demo-user
#RUN mvn dependency:go-offline
COPY ./src/ /demo-user/src
WORKDIR /demo-user
RUN mvn clean install -DskipTests

FROM eclipse-temurin:21-jdk
WORKDIR /demo-user
COPY --from=build /demo-user/target/user-1.0-SNAPSHOT.jar /demo-user/demo-user.jar
EXPOSE 8082
CMD ["java", "-jar", "demo-user.jar"]
