#!/bin/sh
mvn clean package -Dmaven.test.skip=true

##版本号
version="v1.0.1"
#前缀
#prefix="registry.cn-hangzhou.aliyuncs.com/hz-zhk/"
prefix="registry.cn-hangzhou.aliyuncs.com/bigtrack/"

function build(){
  docker build --rm=true  -t $prefix$1":"$version $2
  docker push $prefix$1":"$version
  docker rmi $prefix$1":"$version
}

function app() {
   build park-manager-api  ./park-manager-admin/
   ssh  root@1.94.25.189 "cd /home/apps; sh restart.sh park-manager-api"
}

function monitor() {
   build park-manager-monitor-admin  ./park-manager-extend/park-manager-monitor-admin
   ssh  root@1.94.25.189 "cd /home/apps; sh restart.sh park-manager-monitor-admin"
}


function db() {
   build park-manager-db  ./script/dbinit
#     docker build --rm=true  -t $prefix"mysql:5.7"  ./script/dbinit/
#     docker push $prefix"mysql:5.7"
#     docker rmi $prefix"mysql:5.7"
}

function xxl() {
   build park-manager-xxl-job-admin  ./park-manager-extend/park-manager-xxl-job-admin
   ssh  root@1.94.25.189 "cd /home/apps; sh restart.sh park-manager-xxl-job-admin"
}
function all() {
  app
  monitor
  xxl
}


case $1 in
    app)
    app;;
    db)
    db;;
    monitor)
    monitor;;
    xxl)
    xxl;;
    all)
    all;;
    *)
#exit 0
esac

