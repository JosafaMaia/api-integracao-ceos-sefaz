# Alterado para usar a imagem do registry interno da SEFAZ
FROM rancher-dev.sefaz.ma.gov.br:5000/devops/maven:3.8.3-openjdk-17 AS build

RUN mkdir -p /workspace
WORKDIR /workspace
COPY pom.xml /workspace
COPY src /workspace/src

ARG HELM_ENV
ENV HELM_ENV=$HELM_ENV

# O flag -Dmaven.wagon.http.ssl.insecure=true pode não ser mais necessário
# se o seu Maven já está configurado para usar o Nexus interno via HTTP,
# mas não há problema em mantê-lo por enquanto.
RUN mvn -f pom.xml clean package -Dspring.profiles.active=$HELM_ENV -DskipTests=True -Dmaven.wagon.http.ssl.insecure=true

# Alterado para usar a imagem do registry interno da SEFAZ
FROM rancher-dev.sefaz.ma.gov.br:5000/devops/openjdk-17

COPY --from=build /workspace/target/*.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java","-Xms512M","-Xmx3g","-jar","app.jar"]