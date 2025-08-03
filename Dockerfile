FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

#COPY ./target/uberApp-0.0.1-SNAPSHOT.jar .
#EXPOSE 8080
#
#CMD ["java", "-jar", "uberApp-0.0.1-SNAPSHOT.jar"]

COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN ./mvnw dependency:go-offline

COPY src ./src

CMD ["./mvnw", "spring-boot:run"]