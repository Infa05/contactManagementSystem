package com.solverminds.nova.webConfig;

import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

public class WebConfig  implements WebMvcConfigurer{
	 // ==============================
    // CORS CONFIGURATION
    // ==============================
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                  // allow all endpoints
                .allowedOrigins("*")                // allow all origins, change in production
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(false)
                .maxAge(3600);
    }


    // ==============================
    // INTERCEPTORS (OPTIONAL)
    // ==============================
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Example: logging interceptor
        // registry.addInterceptor(new LoggingInterceptor())
        //         .addPathPatterns("/api/**");
    }
}
