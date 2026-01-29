package com.example.cachelab.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI cacheLabOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cache Resilience Lab API")
                        .version("1.0.0")
                        .description("用於快取穿透/擊穿/雪崩與策略比較的學習 API"));
    }
}
