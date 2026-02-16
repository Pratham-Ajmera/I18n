# Stage 1: Build the WAR file
FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /build
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run with real Tomcat (best for JSP)
FROM tomcat:10.1-jre21

# Remove default apps
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy your WAR and deploy as ROOT
COPY --from=builder /build/target/*.war /usr/local/tomcat/webapps/ROOT.war

# Railway PORT handling
ENV PORT=8080
ENV CATALINA_OPTS="-Dserver.port=$PORT -Djava.security.egd=file:/dev/./urandom"

EXPOSE $PORT

CMD ["catalina.sh", "run"]