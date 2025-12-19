# --- Estágio 1: Build (Compilação com JDK 25) ---
# Usamos uma imagem Maven que tenha o JDK 25 instalado
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app

# Copia e baixa dependências
COPY pom.xml .
RUN mvn dependency:go-offline

# Copia código e compila
COPY src ./src
RUN mvn clean package -DskipTests

# --- Estágio 2: Runtime (Execução com JRE 25) ---
# Usamos a imagem leve do Eclipse Temurin para Java 25
FROM eclipse-temurin:25-jre
WORKDIR /app

# Copia o jar gerado
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]