package com.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    public OpenAPI libraryOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Library Service Api")
                        .description("Rest Api For Managing books in the Library System ")
                        .contact(new Contact()
                                .name("Library Backend Team")
                                .email("support@library.com")));
    }
}
