package ro.tuc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient userServiceWebClient() {
        return WebClient.builder()
              // .baseUrl("http://localhost:8083/api/auth") // ruleaza local in aplicatie
                .baseUrl("http://spring-demo:8083/api/auth") //docker
                .build();
    }
}
