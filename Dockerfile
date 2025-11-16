FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/analizator-0.0.1-SNAPSHOT.jar /app/analizator-0.0.1-SNAPSHOT.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/analizator-0.0.1-SNAPSHOT.jar"]