
FROM openjdk:11
WORKDIR /app
COPY . .
RUN ./mvnw clean install
CMD ["java", "-jar", "target/transaction-system.jar"]
