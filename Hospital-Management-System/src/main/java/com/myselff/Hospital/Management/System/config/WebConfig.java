package com.myselff.Hospital.Management.System.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// this is a global config is necessary so angular would  work on its port:
@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer(){

        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:4200")
                        .allowedHeaders("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE","OPTIONS");//Important

                //  registry.addMapping("/**"):
                /*This tells Spring:
"Apply the CORS settings to all HTTP endpoints exposed by this application — regardless of path."*/
            }
        };
    

    }
}

// It's also possible to do in each controller:

//@CrossOrigin(origins = "http://localhost:4200")
//@RestController
//@RequestMapping("/api/v1")
//public class YourController { ... }
