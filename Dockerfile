#FROM maven:3.9.6-eclipse-temurin-17 AS build
#WORKDIR /app
#COPY pom.xml .
#COPY src ./src
#RUN mvn -DskipTests clean package
#
#FROM openjdk:17-jdk
#WORKDIR /app
#COPY --from=build /app/target/*.jar app.jar
#ENV PORT=10000
#EXPOSE 10000
#CMD ["sh","-c","java -jar app.jar"]


FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -DskipTests clean package

FROM openjdk:17-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENV PORT=10000
EXPOSE 10000
CMD ["sh", "-c", "java -jar app.jar"]
