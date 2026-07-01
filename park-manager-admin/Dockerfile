FROM anapsix/alpine-java:8_server-jre_unlimited

MAINTAINER bigtrack

RUN mkdir -p /shk/server
RUN mkdir -p /shk/server/logs

WORKDIR /shk/server

EXPOSE 8080

ADD ./target/*.jar ./app.jar

ENV TZ=Asia/Shanghai JAVA_OPTS="-Xms256m -Xmx512m -Djava.security.egd=file:/dev/./urandom"

CMD sleep 5; java -jar app.jar $JAVA_OPTS
