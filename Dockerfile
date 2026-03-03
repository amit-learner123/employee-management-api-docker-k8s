FROM eclipse-temurin:21-jre

EXPOSE 8080

ADD target/employeeapi.jar employeeapi.jar



ENTRYPOINT ["java","-jar","employeeapi.jar"]