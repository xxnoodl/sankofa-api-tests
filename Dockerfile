FROM maven:3.9.16-eclipse-temurin-21 
WORKDIR /suite
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src/ ./src/
ENTRYPOINT ["mvn", "test"]
CMD ["-DbaseUrl=http://host.docker.internal:8001"]
