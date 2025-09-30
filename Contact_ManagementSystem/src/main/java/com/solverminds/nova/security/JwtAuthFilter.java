package com.solverminds.nova.security;

import jakarta.servlet.FilterChain;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
@Component
public class JwtAuthFilter  extends OncePerRequestFilter{
	 private static final Logger logger = LoggerFactory.getLogger(JwtAuthFilter.class);
	    private final JwtUtil jwtUtil;

	    public JwtAuthFilter(JwtUtil jwtUtil){
	        this.jwtUtil = jwtUtil;
	    }

	    @Override
	    protected void doFilterInternal(HttpServletRequest request,
	                                    HttpServletResponse response,
	                                    FilterChain chain) throws ServletException, IOException {

	        String header = request.getHeader("Authorization");
	        logger.info("filterchain called>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
	        if(header != null && header.startsWith("Bearer ")){
	            String token = header.substring(7);
	            if(jwtUtil.validateToken(token)){
	                String username = jwtUtil.extractUsername(token);
	                String role = jwtUtil.extractRole(token);

	                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
	                        username, null, Collections.singletonList(new SimpleGrantedAuthority(role))
	                );
	                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContextHolder.getContext().setAuthentication(auth);
	                logger.info("Authenticated user {} with role {}", username, role);
	            }
	        }

	        chain.doFilter(request, response);
	    }
}
