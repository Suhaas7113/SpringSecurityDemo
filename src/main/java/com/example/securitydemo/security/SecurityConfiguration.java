package com.example.securitydemo.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {

    @Autowired
    private CustomAuthenticationEntry authenticationEntryPoint;

    @Autowired
    private CustomAccessDenied accessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth
                            // .requestMatchers("/admin/**").hasRole("ADMIN")
                            // .requestMatchers("/employee/**").hasRole("USER")
                            .anyRequest().authenticated())
                    .httpBasic(Customizer.withDefaults())
                    .exceptionHandling(exception -> exception
                            .authenticationEntryPoint(authenticationEntryPoint)
                            .accessDeniedHandler(accessDeniedHandler))               
                    .build();
    }

    @Bean
    public UserDetailsManager userDetails(){
        UserDetails user1 = User
                            .withUsername("admin")
                            .password("{noop}admin@123")
                            .roles("ADMIN")
                            .build();
        UserDetails user2 = User
                            .withUsername("user")
                            .password("{noop}user@123")
                            .roles("USER")
                            .build();
                            
        return new InMemoryUserDetailsManager(user1,user2);
    }
}
