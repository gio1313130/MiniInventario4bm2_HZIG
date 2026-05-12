FROM eclipse-temurin:25-jdk-alpine
LABEL authors="yo"
ARG JAR-FILE=target/demo1-0.0.1-SNAPSHOT.jar
COPY ${JAR-FILE} app_miniinventario.jar
EXPOSE 8085
ENTRYPOINT  ["java","-jar","app_inventariomini.jar"]