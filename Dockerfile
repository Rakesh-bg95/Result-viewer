FROM openjdk:17-jdk-slim

WORKDIR /Result-Viewer

COPY target/*.jar Result-Viewer.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "Result-Viewer.jar"]
