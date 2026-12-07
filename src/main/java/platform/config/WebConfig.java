package platform.config; // Updated to match your project structure

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * MVC configuration for static resources only.
 *
 * CORS is intentionally NOT configured here anymore - it lives exclusively in
 * {@link CorsConfig} to avoid the duplicate/conflicting mappings that existed
 * before (MVC-level + filter-level).
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // This links the URL /images/ to your physical folder
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:src/main/resources/static/images/");
    }

}