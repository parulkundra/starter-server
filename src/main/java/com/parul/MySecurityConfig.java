package com.parul;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import com.parul.service.AuthService;

@Configuration
@EnableWebSecurity
public class MySecurityConfig {
	
	@Autowired
	private AuthService authService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity.authorizeHttpRequests(authz -> authz
	                .requestMatchers("/user/**").authenticated()
	                .requestMatchers(HttpMethod.POST, "/**").authenticated()
	                .requestMatchers(HttpMethod.PUT, "/**").permitAll()
                .anyRequest().permitAll())
                .oauth2Login(oauth2 -> oauth2
                        .loginPage("/login").successHandler(new MySimpleUrlAuthenticationSuccessHandler("/user", authService)))
                .logout().logoutSuccessUrl("/").permitAll().and()
                .csrf(AbstractHttpConfigurer::disable)
                .build();
    }
    
	//Local testing
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
//        return httpSecurity.authorizeHttpRequests(authz -> authz
//        		.requestMatchers("/**").permitAll()
//                .anyRequest().permitAll())
//        		.csrf(AbstractHttpConfigurer::disable)
//                .build();
//    }

}