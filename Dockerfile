FROM maven:3.8.5-jdk-11-slim as build
WORKDIR /workspace/app

COPY pom.xml .
COPY src src

RUN mvn clean package -DskipTests

FROM adoptopenjdk/openjdk11:jdk-11.0.1.13-slim
VOLUME /tmp

COPY --from=build /workspace/app/target/*.jar /app/spring-boot-application.jar

ENTRYPOINT exec java ${JAVA_OPTS} -Djdk.tls.client.protocols=TLSv1.2 -Djava.security.egd=file:/dev/./urandom -jar /app/spring-boot-application.jar