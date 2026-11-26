package com.shopson.microservices.core;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import com.shopson.microservices.security.AppSecuritySettings;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

@Log4j2 
@Configuration
@ConfigurationProperties("spring.datasource.hikari")
@Getter
@Setter
public class DataSourceConfig extends HikariConfig {

    protected HikariConfig configure(AppSecuritySettings appSecuritySettings) {
        log.info("Configuring DataSource");
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setUsername(appSecuritySettings.getApplicationUsername());
        hikariConfig.setPassword(appSecuritySettings.getApplicationPassword());
        return this;
    }

    @Bean 
    public DataSource dataSource(AppSecuritySettings appSecuritySettings) {
        var dataSource = new HikariDataSource();
        configure(appSecuritySettings).copyStateTo(dataSource);
        return dataSource;
    }
}
