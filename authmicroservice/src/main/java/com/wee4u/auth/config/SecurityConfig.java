package com.wee4u.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.wee4u.auth.filters.JwtAuthFilter;
import com.wee4u.auth.service.CustomUserDetailsService;

import  static  org.springframework.security.config.Customizer.withDefaults;

import org.springframework.beans.factory.annotation.Autowired;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	@Autowired
	JwtAuthFilter jwtAuthFilter; 	
	
	 @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http.csrf(AbstractHttpConfigurer::disable)
	                .authorizeHttpRequests(auth->
	                        auth.requestMatchers("/authenticate").permitAll()
	                                .anyRequest().authenticated());
	        http.addFilterBefore(jwtAuthFilter,UsernamePasswordAuthenticationFilter.class);
	        
	        return http.build();
	    }
	
	
	
	  @Bean
	    public UserDetailsService userDetailsService(){
	        return new CustomUserDetailsService();
	    }
	    @Bean
	     public PasswordEncoder passwordEncoder(){
	        return new BCryptPasswordEncoder();
	     }
	    @Bean
	    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService,
	                                                       PasswordEncoder passwordEncoder){
	        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
	        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
	        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);

	        return new ProviderManager(daoAuthenticationProvider);
	    }
}
