package com.inventory_management.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig  implements WebMvcConfigurer {
    @Override
    public void addCorsMapping(CorsRegistry registry) {
                long max_session_age = 100;
        registry
                .addMapping("/**")
                .allowedOrigins("http://localhost:3000", "https://example.com")
                .allowedHeaders("Authorization", "Content-Type")
                .allowedMethods("HEAD", "OPTIONS", "PUT", "POST", "DELETE", "GET")
                .maxAge(max_session_age);
    }
}
