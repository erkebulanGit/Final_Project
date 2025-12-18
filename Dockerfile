FROM eclipse-temurin:21-jdk
MAINTAINER Erkebulan
COPY final_project.jar my-final-spring-boot-project.jar
ENTRYPOINT ["java", "-jar", "my-final-spring-boot-project.jar"]
