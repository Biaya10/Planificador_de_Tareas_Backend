# ---------- Etapa 1: compilar el proyecto con Gradle ----------
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Primero copiamos solo lo de Gradle para aprovechar la cache de dependencias
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon > /dev/null || true

# Luego el codigo fuente y generamos el .jar (sin tests: necesitan una BD)
COPY src ./src
RUN ./gradlew bootJar --no-daemon -x test

# ---------- Etapa 2: imagen liviana solo para ejecutar ----------
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar

# SnapDeploy envia el puerto en la variable PORT (por defecto 8080)
ENV PORT=8080
EXPOSE 8080

# Limita la memoria para que quepa en el plan gratis y arranca mas rapido con poca CPU
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-XX:TieredStopAtLevel=1", "-jar", "app.jar"]
