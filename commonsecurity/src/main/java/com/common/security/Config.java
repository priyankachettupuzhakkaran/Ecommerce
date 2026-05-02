package com.common.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class Config {
	 @Bean
	    public JwtUtil jwtUtil() {
	        return new JwtUtil();
	    }

	    @Bean
	    public JwtFilter jwtFilter(JwtUtil jwtUtil) {
	        return new JwtFilter(jwtUtil);
	    }

}
