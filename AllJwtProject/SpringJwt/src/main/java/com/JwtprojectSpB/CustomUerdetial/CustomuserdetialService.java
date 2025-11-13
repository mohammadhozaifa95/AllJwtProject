package com.JwtprojectSpB.CustomUerdetial;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.JwtprojectSpB.Repo.UserRepositry;
import com.JwtprojectSpB.model.User;

@Service
public class CustomuserdetialService implements UserDetailsService {

@Autowired
 private  UserRepositry userRepositry;
 @Autowired
 private  PasswordEncoder encoder;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
              User byUsername = userRepositry.
            		  findByUsername(username).
            		  orElseThrow(()->new RuntimeException("User Not found"));         
		              return new Customuserdetials(byUsername);
	}
	
	public ResponseEntity<User>  savedata(User user){
		user.setPassword(encoder.encode(user.getPassword()));
		User save = userRepositry.save(user);
		return ResponseEntity.ok(save);	
	}

	

	
	
		
	
}
