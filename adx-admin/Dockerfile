# syntax=docker/dockerfile:1.6

FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# 先构建并安装 adx-rtb 供 adx-admin 依赖
COPY adx-rtb/pom.xml adx-rtb/pom.xml
COPY adx-rtb/src adx-rtb/src
RUN --mount=type=cache,target=/root/.m2 mvn -f adx-rtb/pom.xml -B -Dmaven.test.skip=true clean install

# 再构建 adx-admin
COPY adx-admin/pom.xml adx-admin/pom.xml
COPY adx-admin/src adx-admin/src
RUN --mount=type=cache,target=/root/.m2 mvn -f adx-admin/pom.xml -B -DskipTests clean package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/adx-admin/target/adx-admin-1.0.0-SNAPSHOT.jar app.jar
ENV JAVA_OPTS="-Xms512m -Xmx1024m"
EXPOSE 8081
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]

