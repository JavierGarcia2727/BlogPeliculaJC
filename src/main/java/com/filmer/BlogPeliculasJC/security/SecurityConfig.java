package com.filmer.BlogPeliculasJC.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.access.AccessDeniedHandler;

import com.filmer.BlogPeliculasJC.config.CustomAccessDeniedHandler;
import com.filmer.BlogPeliculasJC.security.service.UserDetailServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter{

	@Autowired
	 UserDetailServiceImpl userDEtailsServiceImpl;
	
	
	@Bean
	PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	AccessDeniedHandler accessDeniHandler(){
		return new CustomAccessDeniedHandler();
		
	}

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
	
		auth.userDetailsService(userDEtailsServiceImpl).passwordEncoder(passwordEncoder());
		
		
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http.authorizeRequests()
		.antMatchers("/", "/error", "/forbidden", "/layouts", "/login", "/usuario/registro", "/usuario/save", "/uploads/**", "/js/**",
				"/css/**", "/pelicula/ver-comentarios/**", "/cargar-peli").permitAll()
		.anyRequest().authenticated()
		.and()
		.formLogin().loginProcessingUrl("/signin").loginPage("/login").permitAll()
		.defaultSuccessUrl("/").failureUrl("/login?error=true")
		.usernameParameter("username").passwordParameter("password")
		.and()
		.logout().logoutUrl("/logout").logoutSuccessUrl("/").permitAll();
	}
	
	
	
	
	
	
	
	
	
	
}
