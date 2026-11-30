FROM amazoncorretto:21.0.7

ADD api-gateway.jar /usr/app/api-gateway.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/usr/app/api-gateway.jar"]