package com.juliofhernandez.fullstackfoodcatalogue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class FullstackFoodCatalogueApplication {

    public static void main(String[] args) {
        SpringApplication.run(FullstackFoodCatalogueApplication.class, args);
    }

    /**
     * Bean for RestTemplate to make REST calls.
     * This can be used to call external services if needed.
     * * The @LoadBalanced annotation allows this RestTemplate to work with Spring Cloud LoadBalancer,
     * enabling it to resolve service names to instances registered with a discovery service (like Eureka).
     *
     * @return a new instance of RestTemplate
     */
    @Bean
    @LoadBalanced
    public RestTemplate getRestTemplate() {
        return new RestTemplate();
    }
}
