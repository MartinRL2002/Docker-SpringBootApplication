FROM tomcat:10.1-jre11
COPY target/Docker-spring-app.war /usr/local/tomcat/webapps/My-Docker-sbApp.war
EXPOSE 8080