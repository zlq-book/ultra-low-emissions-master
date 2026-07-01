FROM anapsix/alpine-java:8_server-jre_unlimited

MAINTAINER Xhao

RUN mkdir -p /ruoyi/monitor
RUN mkdir -p /ruoyi/monitor/logs

WORKDIR /ruoyi/monitor

EXPOSE 9090

ADD ./target/park-manager-monitor-admin.jar ./app.jar

ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]
