package com.shopson.microservices.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;

import lombok.extern.log4j.Log4j2;

@Log4j2 
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
@Configuration
public class WebSecurityConfig {
    
    @Bean 
    protected DefaultSecurityFilterChain configure(HttpSecurity http) throws Exception {
        log.info("Configuring security filter chain");
        http.csrf(csrf -> csrf.disable());
        authorizePaths(http);
        return http.build();
    }

    private HttpSecurity authorizePaths(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(authorize -> 
            authorize.anyRequest().permitAll() 
            //requestMatchers("").permitAll() // requests that don't need auth, such as health checks
            //.requestMatchers("/swagger-ui.html").hasAuthority("test") // internal tester role
            //.anyRequest().authenticated() //authenticated users have complete access to the rest of the API. Individual endpoints should be secured with @Secured annotations on the controller methods
        );
    }
}
