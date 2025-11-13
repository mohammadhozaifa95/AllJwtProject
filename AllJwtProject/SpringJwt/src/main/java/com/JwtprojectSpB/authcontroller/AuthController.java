package com.JwtprojectSpB.authcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.JwtprojectSpB.CustomUerdetial.CustomuserdetialService;
import com.JwtprojectSpB.Jwt.JwtHelper;
import com.JwtprojectSpB.Refservice.RefreshTokenService;
import com.JwtprojectSpB.UserDto.JwtRequest;
import com.JwtprojectSpB.UserDto.Refreshrequest;
import com.JwtprojectSpB.UserDto.jwtResponce;
import com.JwtprojectSpB.model.RefreshToken;
import com.JwtprojectSpB.model.User;

@RestController
@RequestMapping("/s")
public class AuthController {

	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private RefreshTokenService refreshToken;

	@Autowired
	private JwtHelper jwtHelper;

	@Autowired
	private CustomuserdetialService userDetailsService;

	@PostMapping("/save")
	public ResponseEntity<User> save(@RequestBody User user) {
		System.out.println("Hello.............................");
		ResponseEntity<User> savedata = userDetailsService.savedata(user);
		return savedata;

	}

	@PostMapping("/login")
	public jwtResponce genrateToken(@RequestBody JwtRequest request) {
		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

		UserDetails userByUsername = userDetailsService.loadUserByUsername(request.getUsername());

		String token = jwtHelper.generateToken(userByUsername);
		RefreshToken refreshtoken2 = refreshToken.createToken(userByUsername.getUsername());

		return new jwtResponce(userByUsername.getUsername(), token, refreshtoken2.getRefreshToken());

	}

	@PostMapping("/refresh")
	public jwtResponce generateRefreshToken(@RequestBody Refreshrequest request) throws Exception {

		RefreshToken refreshToken1 = refreshToken.verfyToken(request.getRefreshToken());

		User user = refreshToken1.getUser();
		 UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());

		String newAccessToken = this.jwtHelper.generateToken(userDetails);

		return  jwtResponce.builder().username(user.getUsername()) // username bhejna
				.token(newAccessToken)  // new access token
				.refreshToken(refreshToken1.getRefreshToken()) // same refresh token wapas
				.build();
	}

	@GetMapping("/getAll")
	public String getAll() {
		return "Sucess Fully  Get All Data";

	}

}
