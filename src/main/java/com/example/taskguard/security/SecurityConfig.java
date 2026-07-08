package com.example.taskguard.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.taskguard.service.CustomUserDetailsService;
import com.example.taskguard.util.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Autowired
    CustomUserDetailsService userDetailsService;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder encoder() {
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    AuthenticationProvider authProvider() {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();

        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(encoder());

        return provider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        return http.csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                .requestMatchers(
        "/",
        "/index.html",
        "/login.html",
        "/register.html",
        "/dashboard.html",
        "/initiative.html",
        "/milestone.html",
        "/task.html",
        "/submission.html",
        "/account.html",
        "/css/**",
        "/js/**",
        "/images/**"
).permitAll()

                        .requestMatchers("/auth/**").permitAll()

                        .requestMatchers("/account/**")
                        .hasRole("ADMIN")

                        .requestMatchers("/initiative/**")
                        .hasAnyRole("ADMIN","MANAGER")

                        .requestMatchers("/milestone/**")
                        .hasAnyRole("ADMIN","MANAGER")

                        .requestMatchers("/task/**")
                        .hasAnyRole("ADMIN","MANAGER","EMPLOYEE")

                        .requestMatchers("/submission/**")
                        .hasAnyRole("ADMIN","EMPLOYEE")

                        .anyRequest().authenticated())

                .httpBasic(httpBasic -> httpBasic.disable())

                .formLogin(form -> form.disable())

                .authenticationProvider(authProvider())

                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class)

                .build();
    }

}