package com.example.demo;

import java.sql.DriverManager;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@ConditionalOnProperty("spring.datasource.url")
class DatabaseCheck {
    @Bean
    ApplicationRunner checkDatabase(
            @Value("${spring.datasource.url}") String url,
            @Value("${spring.datasource.username}") String username,
            @Value("${spring.datasource.password}") String password) {
        return args -> {
            try (var connection = DriverManager.getConnection(url, username, password);
                 var statement = connection.createStatement();
                 var result = statement.executeQuery("SELECT current_database()")) {
                if (result.next()) {
                    LoggerFactory.getLogger(DatabaseCheck.class)
                            .info("Connexion PostgreSQL vérifiée. Base {}", result.getString(1));
                }
            }
        };
    }
}
