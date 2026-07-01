FROM anapsix/alpine-java:8_server-jre_unlimited

MAINTAINER bigtrack

RUN mkdir -p /park/xxljob
RUN mkdir -p /park/xxljob/logs

WORKDIR /park/xxljob

ENV TZ=PRC
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

EXPOSE 9100

ADD ./target/park-manager-xxl-job-admin.jar ./app.jar

ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]



