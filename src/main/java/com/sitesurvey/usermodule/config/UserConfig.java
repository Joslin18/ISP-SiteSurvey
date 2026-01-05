package com.sitesurvey.usermodule.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import com.sitesurvey.usermodule.model.enums.Role;

@Configuration
public class UserConfig {

    private final PasswordEncoder encoder;

    public UserConfig(PasswordEncoder encoder) {
        this.encoder = encoder;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("eren")
                .password(encoder.encode("yeagar"))
                .roles(Role.ENGINEER.toString())
                .build();
        return new InMemoryUserDetailsManager(user);
    }
}