test links

http://localhost:8080/eureka

http://localhost:8080/swagger-ui.html

http://localhost:8080/api/product


how to add new service

1- add new module
2- add the module to the perant pom
3- add this to the service pom
```xml 
        <dependency>    
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-config</artifactId>
        </dependency>
```
4- add this to application.yaml
```yaml
spring:
  application:
    name: temp-service
  config:
    import: "configserver:http://localhost:8888"
```
5- add it's properties file in the config server 
6- add this to the properties file in the config server
```yaml
server:
  port: 0
```
to make eureka service choose the port on it's own

7- add this to the api-gateway properties file 
```yaml
      - name: Product Service
        url: /aggregate/product-service/v3/api-docs
```
8- add this to the api-gateway routesconfig file 
```java
// Product Service
                .route("product-service", r -> r
                        .path("/api/product/**")
                        .uri("lb://product-service"))

                // Swagger Aggregation — Product
                .route("product-service-api-docs", r -> r
                            .path("/aggregate/product-service/v3/api-docs")
                        .filters(f -> f.rewritePath(
                                "/aggregate/product-service/v3/api-docs",
                                "/v3/api-docs"
                        ))
                        .uri("lb://product-service"))
```