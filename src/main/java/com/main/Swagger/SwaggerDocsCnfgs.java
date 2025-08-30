package com.main.Swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.Collections;

@Configuration
@EnableSwagger2
public class SwaggerDocsCnfgs {

    @Bean
    public Docket createDocket() {
        return new Docket(DocumentationType.SWAGGER_2)
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.main.Controller"))
                .paths(PathSelectors.regex("/tourist.*"))
                .build()
                .useDefaultResponseMessages(true)
                .apiInfo(getApiInfo());
    }

    private ApiInfo getApiInfo() {
        return new ApiInfo(
                "Tourist Management API",                         // Title
                "API documentation for Tourist Management System",// Description
                "3.4 RELEASE",                                             // Version
                "https://github.com/terms",                       // Terms of service URL
                new Contact("Kalyani", "https://github.com/kalyani", "kalyanipathipaka12@gmail.com"), // Contact
                "API License",                                     // License
                "https://apachi.org/license/api",                     // License URL
                Collections.emptyList()                            // Vendor extensions
        );
    }
}
