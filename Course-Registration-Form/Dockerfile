# Stage 1: build
FROM maven:3.9.0-eclipse-temurin-17-alpine AS build
WORKDIR /app

# copy pom first for layer caching
COPY pom.xml ./

# optional: download dependencies offline to speed up rebuilds
RUN mvn -B -f pom.xml -DskipTests dependency:go-offline

# copy source files after dependencies are cached
COPY src ./src
# if you have other modules/resources, copy them too:
# COPY settings.xml .
# COPY modules/module-a/pom.xml modules/module-a/pom.xml
# COPY modules/module-a/src modules/module-a/src

# build the project
RUN mvn -B -f pom.xml -DskipTests package

# Stage 2: runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ENV PORT=8080
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${PORT}"]
