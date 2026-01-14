package com.application.inventory.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class GraphqlConfig {

    String graphqlUrl = "http://localhost:8080/graphql";

    @Bean
    public HttpGraphQlClient graphQlClient(){
        WebClient webClient = WebClient.builder().baseUrl(graphqlUrl).build();
        return HttpGraphQlClient.builder(webClient).build();
    }
}
