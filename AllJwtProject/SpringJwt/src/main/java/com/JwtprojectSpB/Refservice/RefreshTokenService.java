package com.JwtprojectSpB.Refservice;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.JwtprojectSpB.Repo.RefreshTokenRepo;
import com.JwtprojectSpB.Repo.UserRepositry;
import com.JwtprojectSpB.model.RefreshToken;
import com.JwtprojectSpB.model.User;

@Service
public class RefreshTokenService {
	
	private final Integer timing=5*60*60*1000;
	 @Autowired
	private RefreshTokenRepo tokenRepo;
	
    @Autowired
	private UserRepositry userRepositry;
    
    //create Refresh Token
	public RefreshToken createToken(String userName) {
	
		 User user = userRepositry.findByUsername(userName)
	    .orElseThrow(()-> new RuntimeException("User Not Found"));
		 
		 RefreshToken refreshToken1=user.getRefreshToken();
		 
		     if(refreshToken1==null) {
			 refreshToken1 = RefreshToken.builder()
						.refreshToken(UUID.randomUUID().toString())
						.expriy(Instant.now().plusMillis(timing))
						.user(user)
						.build(); 
		 }else {
			refreshToken1.setExpriy(Instant.now().plusMillis(timing));
		}
		
		 user.setRefreshToken(refreshToken1);
		 
		 tokenRepo.save(refreshToken1);
		
		return refreshToken1;	
	}
	
	   //Verify Refresh Token
	    public RefreshToken verfyToken(String refreshToken) throws Exception {
		
		RefreshToken refreshTokenob = tokenRepo.findById(refreshToken)
				
	    .orElseThrow(()->new RuntimeException("User NOT found"));
		
		if (refreshTokenob.getExpriy().compareTo(Instant.now())<0) {
			 throw new Exception("Refresh Token Expire");
		}
		return refreshTokenob;
		
	
		
	}
}
