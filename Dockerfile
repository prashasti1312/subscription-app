FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY build/libs/*.jar app.jar

EXPOSE 8084

ENTRYPOINT ["java","-Xms256m","-Xmx512m","-jar","app.jar"]