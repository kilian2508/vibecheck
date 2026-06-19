package at.kaindorf.htl.vibecheck.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    // Reads the comma-separated list from properties and converts to a List
    @Value("${app.cors.allowed-origins}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 1. Apply to all endpoints
                .allowedOrigins(allowedOrigins) // 2. Inject dynamic origins
                .allowedMethods("GET", "POST") // 3. Allowed HTTP methods
                .allowedHeaders("*") // 4. Allow all headers
                .allowCredentials(true) // 5. Allow cookies/auth tokens to be sent
                .maxAge(3600); // 6. Cache the preflight (OPTIONS) request for 1 hour
    }
}
