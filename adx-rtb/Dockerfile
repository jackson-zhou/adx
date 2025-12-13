FROM registry.cn-beijing.aliyuncs.com/adhub/centos-7:0.1

WORKDIR /app

COPY target/adx-rtb-0.0.1-SNAPSHOT.jar app.jar

ENV JAVA_OPTS="-Xms512m -Xmx1024m"

EXPOSE 8082

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]

