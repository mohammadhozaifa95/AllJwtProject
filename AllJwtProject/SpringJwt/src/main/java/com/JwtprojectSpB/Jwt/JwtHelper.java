package com.JwtprojectSpB.Jwt;

import java.security.Key;



import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtHelper {

  
    private static final String SECRET = "huzaifa_secret_key_which_is_long_enough_to_be_secure_123456";

    // ✅ Key object generate kiya gaya SECRET key se (Modern Best Practice)
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    // ✅ 1. Username extract karne ke liye method (Subject = username hota hai JWT me)
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // ✅ 2. Token ka expiry date extract karne ke liye
   
    // ✅ 3. Generic method jo kisi bhi claim ko extract karne me help karta hai
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);  // Niche wale method se claims nikalta hai
        return claimsResolver.apply(claims);
    }

    // ✅ 3.1 Token me se saare claims extract karta hai (internal use ke liye)
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // ✅ 4. Token generate karta hai, userDetails se (spring security ka object)
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();  // Extra data agar bhejna ho
        return createToken(claims, userDetails.getUsername());
    }

    // ✅ 4.1 Internal method: token banata hai with subject, issued date, expiry etc.
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)  // yahi username hota hai
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000 *60)) // 10 hrs
                .signWith(key, SignatureAlgorithm.HS256) // 🔐 secure digital signature
                .compact();  // final JWT banakar return karta hai
    }

    // ✅ 5. Validate karta hai ki token valid hai ya nahi: username match aur expiry check
    public Boolean validateToken(String token, String username) {
        final String byusername = extractUsername(token); // extractUsername method ka use
        return (byusername.equals(username) && !isTokenExpired(token));
    }
}
