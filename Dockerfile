
FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/lib-discovery-0.0.1-SNAPSHOT.jar /app/lib-discovery-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java", "-jar", "/app/lib-discovery-0.0.1-SNAPSHOT.jar"]

EXPOSE 8761