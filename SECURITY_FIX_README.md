# Spring Security CVE-2022-22978 漏洞修复说明

## 漏洞描述
VMware Tanzu pinniped 存在授权问题漏洞，该漏洞源于在应用程序中使用 RegexRequestMatcher 以及正则表达式的通配符（.）处理不受信任的输入时存在输入验证错误。

## 修复方案
根据官方建议，需要将 Spring Security 升级到以下安全版本：
- 5.4.x 版本使用者建议升级至 5.4.11 及其以上
- 5.5.x 版本使用者建议升级至 5.5.7 及其以上
- 5.6.x 版本使用者建议升级至 5.6.4 及其以上

## 修复步骤

1. 在 adx-admin 模块的 pom.xml 文件中，我们已经添加了显式的 Spring Security 依赖版本：

```xml
<!-- spring security 安全认证 -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
    <exclusions>
        <exclusion>
            <groupId>org.springframework.security</groupId>
            <artifactId>spring-security-web</artifactId>
        </exclusion>
        <exclusion>
            <groupId>org.springframework.security</groupId>
            <artifactId>spring-security-config</artifactId>
        </exclusion>
    </exclusions>
</dependency>
<!-- 升级 Spring Security 到安全版本 -->
<dependency>
    <groupId>org.springframework.security</groupId>
    <artifactId>spring-security-web</artifactId>
    <version>5.4.11</version>
</dependency>
<dependency>
    <groupId>org.springframework.security</groupId>
    <artifactId>spring-security-config</artifactId>
    <version>5.4.11</version>
</dependency>
```

2. 这样做可以确保即使 Spring Boot 版本较低，Spring Security 组件也使用的是安全版本。

## 验证修复

可以通过以下命令验证依赖版本：

```bash
mvn dependency:tree | grep -i security
```

应该显示类似以下的输出：
```
[INFO] +- org.springframework.boot:spring-boot-starter-security:jar:2.4.4:compile
[INFO] +- org.springframework.security:spring-security-web:jar:5.4.11:compile
[INFO] |  +- org.springframework.security:spring-security-core:jar:5.4.5:compile
[INFO] +- org.springframework.security:spring-security-config:jar:5.4.11:compile
```

## 部署步骤

1. 将修复后的 pom.xml 文件替换服务器上的原文件
2. 在服务器上重新构建项目：
   ```bash
   mvn clean package -DskipTests
   ```
3. 停止正在运行的服务：
   ```bash
   systemctl stop adx-admin
   ```
4. 备份原始 JAR 文件：
   ```bash
   cp /opt/adx/adx-admin.jar /opt/adx/adx-admin.jar.backup
   ```
5. 将新构建的 JAR 文件复制到部署目录：
   ```bash
   cp target/adx-admin-0.0.1-SNAPSHOT.jar /opt/adx/adx-admin.jar
   ```
6. 启动服务：
   ```bash
   systemctl start adx-admin
   ```

## 注意事项

1. 建议在执行前对服务器进行快照备份
2. 如果构建过程中遇到编译错误，请联系开发团队解决代码兼容性问题
3. 部署后应验证服务是否正常运行