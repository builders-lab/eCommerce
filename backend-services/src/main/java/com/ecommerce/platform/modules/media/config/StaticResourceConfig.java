package com.ecommerce.platform.modules.media.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {
    private final String[] resourceLocations;

    public StaticResourceConfig(@Value("${app.media.resource-location}") String resourceLocation) {
        this.resourceLocations = Arrays.stream(resourceLocation.split(","))
                .map(String::trim)
                .filter(location -> !location.isEmpty())
                .toArray(String[]::new);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry
                .addResourceHandler("/images/**")
                .addResourceLocations(resourceLocations);
    }
}
