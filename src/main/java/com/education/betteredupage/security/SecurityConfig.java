package com.education.betteredupage.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig
{
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)
	{
		http
			.authorizeHttpRequests(auth -> auth
				.requestMatchers(
					"/",
					"/index.html",
					"/register.html",
					"/login.html",
					"/js/**"
				).permitAll()
				.requestMatchers(
					"/student/register",
					"/teacher/register",
					"/student/login",
					"/teacher/login"
				).permitAll()
				.requestMatchers("/teacher.html").hasRole("TEACHER")
				.requestMatchers("/student.html").hasAnyRole("STUDENT", "TEACHER")
				.requestMatchers("/teacher/**", "/assignment/**", "/grade/**").hasRole("TEACHER")
				.requestMatchers("/student/**").hasAnyRole("STUDENT", "TEACHER")
				.anyRequest().authenticated()
			)
			.csrf(AbstractHttpConfigurer::disable)
			.headers(headers -> headers
				.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable)
			);
		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception
	{
		return configuration.getAuthenticationManager();
	}
}
