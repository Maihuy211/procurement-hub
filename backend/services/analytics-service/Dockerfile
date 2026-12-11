FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S phgroup && adduser -S phuser -G phgroup
COPY build/libs/*.jar app.jar
USER phuser
EXPOSE 8091
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
