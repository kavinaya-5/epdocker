FROM eclipse-temurin:21.0.11_10-jdk-jammy
COPY target/epdocker-0.0.1-SNAPSHOT.jar epdocker-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java" ,"-jar" ,"epdocker-0.0.1-SNAPSHOT.jar"]