package com.telusko.springsecurity;

//It is separte learning of Spring security

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

@SpringBootApplication
public class SpringSecurityLearningApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityLearningApplication.class, args);
	}
	
//	  @Bean
//	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//	        http
//	            .csrf(csrf -> csrf
//	                .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
//	            )
//	            .authorizeHttpRequests(auth -> auth
//	                .anyRequest().permitAll() // For testing / learning
//	            );
//	        return http.build();
//	    }

}
