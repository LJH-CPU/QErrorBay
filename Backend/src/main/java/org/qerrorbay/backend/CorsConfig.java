package org.qerrorbay.backend;
//

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration      // ← 告诉 Spring 这是配置类
public class CorsConfig {

    @Bean           // ← 注册到容器
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")          // 对所有接口生效
                        .allowedOriginPatterns("*") // 允许所有来源（生产可改具体域名）
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true);    // 允许带 cookie/session
            }
        };
    }
}