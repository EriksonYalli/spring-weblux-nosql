package com.erikson.product.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@Configuration
@EnableReactiveMongoRepositories(basePackages = "com.erikson.product.repository")
@EnableReactiveMongoAuditing
public class MongoConfig {
    // Configuración de MongoDB lista para usar
    // La conexión se configura en application.yml
}
