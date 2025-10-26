package ru.netology.springHibernateTask.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true, prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers("/persons/by-city").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .permitAll()
                )
                .logout(logout -> logout
                        .permitAll()
                );
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails readUser = User.builder()
                .username("reader")
                .password(passwordEncoder.encode("readpass"))
                .roles("READ")
                .build();
        UserDetails writeUser = User.builder()
                .username("writer")
                .password(passwordEncoder.encode("writepass"))
                .roles("WRITE")
                .build();
        UserDetails deleteUser = User.builder()
                .username("deleter")
                .password(passwordEncoder.encode("deletepass"))
                .roles("DELETE")
                .build();
        UserDetails writeDeleteUser = User.builder()
                .username("writer_deleter")
                .password(passwordEncoder.encode("wdpass"))
                .roles("WRITE", "DELETE")
                .build();
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin"))
                .roles("READ", "WRITE", "DELETE", "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(readUser, writeUser, deleteUser, writeDeleteUser, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}