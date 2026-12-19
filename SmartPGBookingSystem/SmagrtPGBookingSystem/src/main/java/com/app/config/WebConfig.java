package com.app.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        Path uploadPath = Paths.get("uploads");

        String uploadDirectory =
                uploadPath.toFile().getAbsolutePath();

        System.out.println("UPLOAD DIRECTORY: " + uploadDirectory);

        registry
                .addResourceHandler("/uploads/**")
                .addResourceLocations(
                        "file:" + uploadDirectory + "/"
                );
    }
}