package com.vitawell.apigateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.RouteLocator;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "eureka.client.register-with-eureka=false",
        "eureka.client.fetch-registry=false"
})
class ApiGatewayApplicationTests {

    @Autowired
    private RouteLocator routeLocator;

    @Test
    void contextLoadsAndRegistersVitaWellRoutes() {
        List<String> routeIds = routeLocator.getRoutes()
                .map(route -> route.getId())
                .collectList()
                .block();

        assertTrue(routeIds != null && routeIds.contains("nutrition-service"),
                "Expected route 'nutrition-service' to be registered in API Gateway");
        assertTrue(routeIds.contains("fitness-management-service"),
                "Expected route 'fitness-management-service' to be registered in API Gateway");
    }
}
