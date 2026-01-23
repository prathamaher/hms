
package com.hms.backend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	// @Autowired private JwtAuthFilter jwtAuthFilter;

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		/*
		 * http.csrf(csrf -> csrf.disable()) .sessionManagement(sess ->
		 * sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		 * .authorizeHttpRequests(auth ->
		 * auth.requestMatchers("/auth/**").permitAll().requestMatchers("/admin/**")
		 * .hasRole("ADMIN").requestMatchers("/doctor/**").hasRole("DOCTOR").
		 * requestMatchers("/patient/**")
		 * .hasRole("PATIENT").anyRequest().authenticated())
		 * .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
		 * 
		 * return http.build();
		 */

		http.csrf(csrf -> csrf.disable())
				.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());

		return http.build();
	}
}
