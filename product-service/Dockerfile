# Built by Render from the repository root (dockerContext: .), see render.yaml.
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src
# The parent pom lists every module, so the reactor needs all module poms.
COPY pom.xml .
COPY eureka-server/pom.xml eureka-server/
COPY user-service/pom.xml user-service/
COPY product-service/pom.xml product-service/
COPY order-service/pom.xml order-service/
COPY api-gateway/pom.xml api-gateway/
COPY product-service/src product-service/src
RUN mvn -q -B -DskipTests -pl product-service -am package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /src/product-service/target/product-service-*.jar app.jar
# Render's free instances have 512 MB of RAM: keep the JVM small.
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=65 -XX:+UseSerialGC -Xss512k -XX:TieredStopAtLevel=1"
CMD ["java", "-jar", "app.jar"]
