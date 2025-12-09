# Stage 1: Build Jar
FROM maven:3.9.9-eclipse-temurin-17 AS builder
#Set the working directory
WORKDIR /app
#Copy the pom and src folder
COPY pom.xml .
COPY src ./src
#Build file jar (skip tests for faster build)
RUN mvn -e -X clean package -DskipTests

# Stage 2: Runtime
FROM eclipse-temurin:17-jre AS runner
#Set the working directory
WORKDIR /app
#Copy the jar from the build stage
COPY --from=builder /app/target/Studify-*.jar app.jar
#Expose the port the app runs on
EXPOSE 8082
#Command to run the jar file
ENTRYPOINT ["java","-jar","app.jar"]