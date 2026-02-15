# Build stage
FROM maven:3.9.6-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Run stage
FROM tomcat:9.0-jdk17-temurin-alpine
# Remove default webapps
RUN rm -rf /usr/local/tomcat/webapps/*
# Copy war file
COPY --from=build /app/target/blog-cms.war /usr/local/tomcat/webapps/ROOT.war
# Expose port 8080 (standard for Tomcat in Docker)
EXPOSE 8080
CMD ["catalina.sh", "run"]
