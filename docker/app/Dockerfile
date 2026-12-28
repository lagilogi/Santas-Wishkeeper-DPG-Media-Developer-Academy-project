FROM maven:4.0.0-rc-7-eclipse-temurin-25-alpine AS build
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY . .
RUN mvn clean package

FROM eclipse-temurin:25-jre-alpine AS final

RUN addgroup -S appgroup && adduser -S appuser -G appgroup

WORKDIR /app

EXPOSE 8080

COPY --from=build --chown=appuser:appgroup /app/target/*.jar .

USER appuser

HEALTHCHECK --interval=30s --timeout=5s --start-period=2s --retries=3 \
CMD wget --spider http://localhost:8080/health || exit 1

CMD ["java", "-jar", "santas-wish-keeper-1.jar"]