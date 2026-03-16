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
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
	{
		http
			.authorizeHttpRequests(auth -> auth
				.requestMatchers(
					"/",
					"/index.html",
					"/login.html",
					"/register.html",
					"/js/**"
				).permitAll()
				.requestMatchers(
					"/student/login",
					"/teacher/login",
					"/director/login",
					"/director/register"
				).permitAll()

				.requestMatchers("/director.html").hasRole("DIRECTOR")
				.requestMatchers("/teacher.html").hasRole("TEACHER")
				.requestMatchers("/student.html").hasAnyRole("STUDENT", "TEACHER")

				.requestMatchers("/director/**").hasRole("DIRECTOR")
				.requestMatchers("/teacher/register", "/student/register").hasRole("DIRECTOR")

				// Assignment routes - specific first, catch-all last
				.requestMatchers("/assignment/post").hasRole("TEACHER")
				.requestMatchers("/assignment/classroom/**").hasAnyRole("STUDENT", "TEACHER")
				.requestMatchers("/assignment/teacher/**").hasRole("TEACHER")
				.requestMatchers("/assignment/**").hasRole("TEACHER")

				// Grade routes
				.requestMatchers("/grade/post").hasRole("TEACHER")
				.requestMatchers("/grade/student/**").hasAnyRole("STUDENT", "TEACHER")
				.requestMatchers("/grade/**").hasRole("TEACHER")

				// Student routes
				.requestMatchers("/student/**").hasAnyRole("STUDENT", "TEACHER")

				// Teacher routes
				.requestMatchers("/teacher/**").hasRole("TEACHER")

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
