package org.example.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RoutesConfig  {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                // Eureka Dashboard
                .route("discovery-service", r -> r
                        .path("/eureka")
                        .filters(f -> f.setPath("/"))
                        .uri("http://localhost:8761"))

                // Eureka Static Resources
                .route("discovery-server-static", r -> r
                        .path("/eureka/**")
                        .uri("http://localhost:8761"))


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

                .build();
    }

}
