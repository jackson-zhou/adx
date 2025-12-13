#!/usr/bin/env bash
if [[ -z "$1" ]]; then
    echo "ERROR: please input profile:[sheshaobin|dev|prod]!!!"
    exit 1
fi
cd ..
env=$1
echo ${env}

cp src/main/resources/application-${env}.yml src/main/resources/application.yml

mvn package -DskipTests