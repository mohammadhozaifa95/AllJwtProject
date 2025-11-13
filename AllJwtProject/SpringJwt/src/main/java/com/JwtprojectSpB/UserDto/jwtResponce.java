package com.JwtprojectSpB.UserDto;

import lombok.Builder;

@Builder
public class jwtResponce {
private String username;
private String token;
private String refreshToken;
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getToken() {
	return token;
}
public void setToken(String token) {
	this.token = token;
}
public String getRefreshToken() {
	return refreshToken;
}
public void setRefreshToken(String refreshToken) {
	this.refreshToken = refreshToken;
}
public jwtResponce(String username, String token, String refreshToken) {
	
	this.username = username;
	this.token = token;
	this.refreshToken = refreshToken;
}
public jwtResponce() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "jwtResponce [username=" + username + ", token=" + token + ", refreshToken=" + refreshToken + "]";
}

}
