package com.example.clickhouseanalytics.config;

import com.clickhouse.jdbc.ClickHouseDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.Properties;

@Configuration
public class DataSourceConfig {

    @Bean(name = "clickHouseDataSource")
    public DataSource clickHouseDataSource() {
        Properties properties = new Properties();
        properties.setProperty("user", "admin");
        properties.setProperty("password", "admin123");

        try {
            return new ClickHouseDataSource("jdbc:clickhouse://localhost:8123/default", properties);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create ClickHouse DataSource", e);
        }
    }
}
