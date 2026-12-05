FROM eclipse-temurin:25-jre
LABEL maintainer="seetha"
WORKDIR /ecommerce-app
COPY target/ecommerce-0.0.1-SNAPSHOT.jar ecommerceapp.jar
ENTRYPOINT ["java", "-jar", "ecommerceapp.jar"]