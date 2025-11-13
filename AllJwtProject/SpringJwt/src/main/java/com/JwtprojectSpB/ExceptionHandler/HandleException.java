package com.JwtprojectSpB.ExceptionHandler;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.annotations.Comment;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class HandleException implements AuthenticationEntryPoint {

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		// TODO Auto-generated method stub
		response.setContentType("Application/json");
		response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
		
		Map<String, Object> map=new HashMap<>();
		map.put("path", request.getServletPath());
		map.put("massage", authException.getMessage());
		map.put("status", "401");
		
		ObjectMapper mapper=new ObjectMapper();
		
		response.getWriter().write(mapper.writeValueAsString(map));
		
	}

}
