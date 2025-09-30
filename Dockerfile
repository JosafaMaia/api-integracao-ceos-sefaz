FROM maven:3.8.3-openjdk-17 AS build
RUN mkdir -p /workspace
WORKDIR /workspace
COPY pom.xml /workspace
COPY src /workspace/src

ARG HELM_ENV
ENV HELM_ENV=$HELM_ENV

RUN mvn -f pom.xml clean package -Dspring.profiles.active=$HELM_ENV -DskipTests=True -Dmaven.wagon.http.ssl.insecure=true

FROM registry.access.redhat.com/ubi8/openjdk-17
COPY --from=build /workspace/target/*.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java","-Xms512M","-Xmx3g","-jar","app.jar"]
