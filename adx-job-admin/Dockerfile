FROM registry.cn-beijing.aliyuncs.com/adhub/centos-7:0.1

WORKDIR /app

COPY target/adx-job-admin-2.4.0-SNAPSHOT.jar app.jar

ENV JAVA_OPTS="-Xms512m -Xmx1024m"

EXPOSE 8088

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
