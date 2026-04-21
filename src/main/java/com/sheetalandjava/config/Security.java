package com.sheetalandjava.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import com.sheetalandjava.EmployeeManagementSystemApplication;
import com.sheetalandjava.service.CustomUserService;

@Configuration
@EnableWebSecurity
public class Security {

    private final EmployeeManagementSystemApplication employeeManagementSystemApplication;
	
	@Autowired
	CustomUserService customUserService;

    Security(EmployeeManagementSystemApplication employeeManagementSystemApplication) {
        this.employeeManagementSystemApplication = employeeManagementSystemApplication;
    } 
	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authManager(HttpSecurity http) throws Exception
	{
		AuthenticationManagerBuilder auth= http.getSharedObject(AuthenticationManagerBuilder.class);
		
		auth.userDetailsService(customUserService)
		.passwordEncoder(encoder());
		
		return auth.build();
		
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource()
	{
		CorsConfiguration config= new CorsConfiguration();
		config.setAllowedOrigins(List.of("http://localhost:4200"));
		config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
		config.setAllowedHeaders(List.of("*"));
		config.setAllowCredentials(true);  //from frontend set true
		
		UrlBasedCorsConfigurationSource source= new UrlBasedCorsConfigurationSource();
		
		source.registerCorsConfiguration("/**", config);
		
		return source;
	}
	
	//Authenticate user
	
//	@Bean
//	public DaoAuthenticationProvider authenticateUser()
//	{
//		DaoAuthenticationProvider provider= new DaoAuthenticationProvider(customUserService);
//		
//		provider.setPasswordEncoder(encoder());
//		
//		return provider;
//		
//	}
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity http) throws Exception
	{
		
		
		http.cors(cors -> cors.configurationSource(corsConfigurationSource()))    //enable cors
		.csrf(csrf->csrf.disable())
		.authorizeHttpRequests(auth -> {
			
			auth.requestMatchers("/emp/login", "/auth/**").permitAll().anyRequest().authenticated();
			}).formLogin(form->form.disable())   //this is for browser
		.httpBasic(Customizer.withDefaults())   //this is for postman
		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED));
		
		
				return http.build();
	}
	
	

}
