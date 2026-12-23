package com.example.springlibrary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SpringLibraryApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringLibraryApplication.class);
    }
}
