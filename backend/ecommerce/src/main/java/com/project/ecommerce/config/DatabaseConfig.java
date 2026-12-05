package com.project.ecommerce.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Bean
    @Primary
    @ConfigurationProperties("spring.datasource")
    public DataSourceProperties mysqlDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @Primary
    public DataSource mysqlDataSource(
            @Qualifier("mysqlDataSourceProperties")
            DataSourceProperties properties) {

        return properties.initializeDataSourceBuilder().build();
    }

    @Bean
    @ConditionalOnProperty(name = "rag.enabled", havingValue = "true")
    @ConfigurationProperties("rag.datasource")
    public DataSourceProperties ragDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConditionalOnProperty(name = "rag.enabled", havingValue = "true")
    public DataSource ragDataSource(
            @Qualifier("ragDataSourceProperties")
            DataSourceProperties properties) {

        return properties.initializeDataSourceBuilder().build();
    }

    @Bean
    @ConditionalOnProperty(name = "rag.enabled", havingValue = "true")
    public JdbcTemplate ragJdbcTemplate(
            @Qualifier("ragDataSource") DataSource dataSource) {

        return new JdbcTemplate(dataSource);
    }

//    @Bean
//    public ApplicationRunner testPostgresConnection(
//            @Qualifier("ragJdbcTemplate") JdbcTemplate jdbcTemplate) {
//
//        return args -> {
//            String databaseName = jdbcTemplate.queryForObject(
//                    "SELECT current_database()", String.class);
//
//            System.out.println("Connected to PostgreSQL database: " + databaseName);
//        };
//    }
}
