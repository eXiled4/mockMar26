package org.example.mockback.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Minimal global CORS configuration.
 *
 * Allows a frontend running on e.g. http://localhost:3000 to access the API at /api/v1/**.
 * In production restrict allowedOrigins to the exact frontend origin(s) instead of "*".
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/v1/**")
                // Allow all origins. Using allowedOriginPatterns("*") lets Spring echo the
                // request Origin back in Access-Control-Allow-Origin which is required when
                // allowCredentials(true) is used. Be cautious: this effectively allows any
                // website to make credentialed requests to your API. In production prefer
                // listing explicit trusted origins instead.
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}

