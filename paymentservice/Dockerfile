FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY build/libs/paymentservice-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8084
EXPOSE 9091
ENTRYPOINT ["java", "-jar", "app.jar"]