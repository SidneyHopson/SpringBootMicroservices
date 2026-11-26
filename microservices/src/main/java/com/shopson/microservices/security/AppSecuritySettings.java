package com.shopson.microservices.security;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2 
@Component 
@ConfigurationProperties(prefix = "application.app-security")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppSecuritySettings {
    private String applicationUsername;
    private String applicationPassword;

    @PostConstruct
    public void init() {
        initializeCredentials();
    }

    public void initializeCredentials() {
        log.info("Initializing application credentials, username found: {} password found: {}",
            !applicationUsername.isBlank(),
            !applicationPassword.isBlank()
        );
    }
}
