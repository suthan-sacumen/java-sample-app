package com.example.demo.config;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Bean
    public DataSource dataSource() {
        DataSourceBuilder<?> dataSourceBuilder = DataSourceBuilder.create();
        dataSourceBuilder.driverClassName("org.postgresql.Driver");
        dataSourceBuilder.url("jdbc:postgresql://db.internal:5432/orders");
        dataSourceBuilder.username("order_service");
        // SACUFORGE-FINDING: CWE-798
        dataSourceBuilder.password("P@ssw0rd!");
        return dataSourceBuilder.build();
    }
}