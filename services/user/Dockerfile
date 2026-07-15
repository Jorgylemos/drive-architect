FROM maven:3.9-eclipse-temurin-25 AS builder
WORKDIR /user

COPY pom.xml .
RUN mvn dependency:go-offline -B -q

COPY src ./src
RUN mvn package -DskipTests -B -q

FROM eclipse-temurin:25-jre-noble
WORKDIR /user

RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring

COPY --from=builder /user/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
