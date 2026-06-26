
package com.common.security;   
import java.io.IOException;
import java.util.List;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.util.AntPathMatcher;

public class JwtFilter extends OncePerRequestFilter{
	
	private JwtUtil jwtUtil;
    private static final String[] PUBLIC_URLS = {
            "/login",
            "/register"
    };
    private final AntPathMatcher pathMatcher = new AntPathMatcher();
    

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
                String path = request.getServletPath();
                for (String url : PUBLIC_URLS) {
            if (pathMatcher.match(url, path)) {
                filterChain.doFilter(request, response);
                return;
            }
        }
		String authHeader = request.getHeader("Authorization");
		Collection<GrantedAuthority> authorities = null;
		String token = null;
		String username= null;
		if(authHeader != null && authHeader.startsWith("Bearer ") ) {
			token = authHeader.substring(7);
			if (token != null) {
				username = jwtUtil.extractUsername(token);
                String role = jwtUtil.extractRole(token);
                System.out.println(username);
                System.out.println(role);
            authorities =
            Collections.singleton(new SimpleGrantedAuthority(role));
			}

		}
		if (username != null && SecurityContextHolder.getContext().getAuthentication()==null) {
			 
			if(jwtUtil.validateToken(token)) {
				System.out.println("is valid");
				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, null, authorities);
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authToken);
			}
		}
		System.out.println("This point reached");
		filterChain.doFilter(request, response);
	}
	
}

