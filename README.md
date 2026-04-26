# 短链接服务 (Short URL Service)

基于 Spring Boot + JPA + MySQL 开发的短链接生成与重定向系统。

## 功能
- 长链接生成唯一短码
- 访问短链自动跳转到原始链接
- 记录访问次数
- 支持过期时间

## 技术栈
- Java 21
- Spring Boot 3.5.14
- MySQL 8.0
- Spring Data JPA (Hibernate)
- Maven

## 快速开始
1. 确保 MySQL 已启动，并创建数据库 `shorturl`。
2. 修改 `src/main/resources/application.yml` 中的数据库用户名和密码。
3. 运行 `ShorturlApplication` 启动项目。
4. 使用 curl 或 Postman 测试：  
   `POST http://localhost:8080/api/shorten`  
   Body (JSON): `{ "longUrl": "https://www.baidu.com" }`