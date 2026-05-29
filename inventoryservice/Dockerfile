FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY build/libs/inventoryservice-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8083
EXPOSE 9090
ENTRYPOINT ["java", "-jar", "app.jar"]