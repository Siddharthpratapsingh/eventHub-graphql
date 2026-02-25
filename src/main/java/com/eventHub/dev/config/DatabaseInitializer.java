package com.eventHub.dev.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements BeanFactoryPostProcessor, EnvironmentAware {

    private static final Logger log = LoggerFactory.getLogger(DatabaseInitializer.class);

    private Environment environment;

    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        String datasourceUrl = environment.getProperty("spring.datasource.url");
        String username = environment.getProperty("spring.datasource.username");
        String password = environment.getProperty("spring.datasource.password");

        String dbName = datasourceUrl.substring(datasourceUrl.lastIndexOf("/") + 1);
        String baseUrl = datasourceUrl.substring(0, datasourceUrl.lastIndexOf("/")) + "/postgres";

        try (Connection connection = DriverManager.getConnection(baseUrl, username, password);
             Statement statement = connection.createStatement()) {

            ResultSet rs = statement.executeQuery(
                    "SELECT 1 FROM pg_database WHERE datname = '" + dbName + "'");

            if (!rs.next()) {
                statement.executeUpdate("CREATE DATABASE \"" + dbName + "\"");
                log.info("Database '{}' created successfully.", dbName);
            } else {
                log.info("Database '{}' already exists.", dbName);
            }
        } catch (Exception e) {
            log.error("Failed to create database '{}': {}", dbName, e.getMessage());
            throw new RuntimeException("Could not create database: " + dbName, e);
        }
    }
}
