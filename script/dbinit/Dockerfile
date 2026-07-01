FROM mysql:5.7

MAINTAINER bigtrack

ENV TZ=Asia/Shanghai

ADD mysql.cnf /etc/mysql/mysql.cnf

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

#copy ./init.sql  /docker-entrypoint-initdb.d
