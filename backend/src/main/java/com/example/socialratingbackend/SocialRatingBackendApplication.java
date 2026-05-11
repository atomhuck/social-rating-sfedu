package com.example.socialratingbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
    @RestController
public class SocialRatingBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(SocialRatingBackendApplication.class, args);
    }

    @GetMapping("/api/ping")
    public String ping() {
        return "Бэкенд на связи!";
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {  
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}
