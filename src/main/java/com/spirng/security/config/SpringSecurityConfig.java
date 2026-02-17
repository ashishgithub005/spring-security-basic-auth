package com.spirng.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SpringSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){

        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(autherise ->{
                    autherise.requestMatchers("/api/v1/public").permitAll() // This is good, but it might be overridden by basic auth
                            .requestMatchers("/api/v1/private").authenticated();
                          //  .anyRequest().authenticated();
                });

        httpSecurity.httpBasic(withDefaults());  // Basic auth will still be applied globally, causing 401 on /api/v1/public

        // Allow anonymous access to /api/v1/public without requiring basic auth
        //httpSecurity.anonymous().disable(); // Disable anonymous access if needed

        return httpSecurity.build();
    }

//    @Bean
//    public UserDetailsService userDetailsService() {
//        return new InMemoryUserDetailsManager(
//                User.withUsername("user")
//                        .password("{noop}password")
//                        .roles("USER")
//                        .build(),
//                User.withUsername("admin")
//                        .password("{noop}admin")
//                        .roles("ADMIN")
//                        .build()
//        );
//    }
}
