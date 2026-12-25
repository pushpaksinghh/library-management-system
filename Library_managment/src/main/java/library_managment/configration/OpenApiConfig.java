package library_managment.configration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI libraryOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Library Management System API")
                        .description("REST API documentation for Library Management System built with Spring Boot, JPA, MySQL, and Spring Security.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Pushpak Singh")
                                .email("pushpaksingh@gmail.com")));
    }
}

