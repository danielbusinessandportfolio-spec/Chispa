FROM gradle:8.12.1-jdk21 AS build
USER root
RUN mkdir -p /app && chown gradle:gradle /app
USER gradle
WORKDIR /app
COPY --chown=gradle:gradle build.gradle settings.gradle ./
COPY --chown=gradle:gradle src ./src
RUN gradle --no-daemon installDist

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/build/install/chispa/ ./
USER 10001
ENTRYPOINT ["/app/bin/chispa"]
