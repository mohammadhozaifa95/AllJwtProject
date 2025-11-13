package com.JwtprojectSpB.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.JwtprojectSpB.Jwt.JwtHelper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
     @Autowired
	private JwtHelper helper;
     @Autowired
     private UserDetailsService service;
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String userHeader=request.getHeader("Authorization");
		String username=null;
		String token=null;
		if(userHeader !=null && userHeader.startsWith("Bearer ")) {
			token=userHeader.substring(7);
			try {
				 username = helper.extractUsername(token);
			} catch (Exception e) {
				throw new RuntimeException("User Not found from token");
			}	
		}
		
		if(username !=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			  UserDetails userByUsername = service.loadUserByUsername(username);
			  if(helper.validateToken(token, userByUsername.getUsername())) {
				 UsernamePasswordAuthenticationToken authenticationToken=
				 new  UsernamePasswordAuthenticationToken(userByUsername,null,userByUsername.getAuthorities());  
				 authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				 
				 SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			  }
			  
		}
		filterChain.doFilter(request, response);
	}

	/*
	 * @Autowired private JwtHelper jwtHelper;
	 * 
	 * @Autowired private CustomuserdetialService userDetailsService;
	 * 
	 * @Override protected void doFilterInternal(HttpServletRequest request,
	 * HttpServletResponse response, FilterChain filterChain) throws
	 * ServletException, IOException {
	 * 
	 * final String authHeader = request.getHeader("Authorization"); String username
	 * = null; String jwtToken = null;
	 * 
	 * if (authHeader != null && authHeader.startsWith("Bearer ")) { jwtToken =
	 * authHeader.substring(7); username = jwtHelper.extractUsername(jwtToken); }
	 * 
	 * if (username != null &&
	 * SecurityContextHolder.getContext().getAuthentication() == null) { UserDetails
	 * userDetails = userDetailsService.loadUserByUsername(username);
	 * 
	 * if (jwtHelper.validateToken(jwtToken, userDetails)) {
	 * UsernamePasswordAuthenticationToken authToken = new
	 * UsernamePasswordAuthenticationToken( userDetails, null,
	 * userDetails.getAuthorities());
	 * 
	 * authToken.setDetails(new
	 * WebAuthenticationDetailsSource().buildDetails(request));
	 * 
	 * SecurityContextHolder.getContext().setAuthentication(authToken); } }
	 * filterChain.doFilter(request, response); }
	 */
}

