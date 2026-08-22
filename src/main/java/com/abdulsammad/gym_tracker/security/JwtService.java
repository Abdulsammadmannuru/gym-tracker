package com.abdulsammad.gym_tracker.security;

//import java.security.Key;

//import java.util.Optional;
import java.util.function.Function;

import javax.crypto.SecretKey;

//import java.time.LocalDateTime;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.abdulsammad.gym_tracker.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
//import io.jsonwebtoken.security.SignatureAlgorithm;


@Service
public class JwtService {
	
	
	
	
	@Value("${jwt.secret}")
	private String secret_key;
	@Value("${jwt.expiry}")
	private long expiration;
	
	private SecretKey getSignInKey() {
		byte[] keyByte =  Decoders.BASE64.decode(secret_key);
		return Keys.hmacShaKeyFor(keyByte);
	}
	
	public String generateJwtToken(User user) {
		 //User user = optionalUser.get(); 
		return Jwts.builder()
				.subject(user.getEmail())
				.claim("user_id", user.getId())
				.signWith(getSignInKey())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+expiration))
				.compact();
	}
	
	
	//extract all claims then we can easily extarct everything later
	
	private Claims extractAllClaims(String token) {
	    return Jwts.parser()
	            .verifyWith(getSignInKey())
	            .build()
	            .parseSignedClaims(token)
	            .getPayload();
	}
	
	//extract helper method
	private <T> T extractClaim(String token,Function<Claims, T> claimsResolver) {
		Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}
	//extract UserName

	public String extractUsername(String token) {
	    return extractClaim(token, Claims::getSubject);
	}
	//extract Expiration
	public Date extractExpiration(String token) {
		
		return  extractClaim(token, Claims::getExpiration);
	}
	//extract IssueAt
	public Date extractIssuedAt(String token) {
		
		return  extractClaim(token, Claims::getIssuedAt);
	}
	//we need to create a method which helps to tell valid token and is token expried or not.
	
	
	//here we are checking the toekn is expried or not
	public boolean isTokenExpired(String token) {
		 Date expiration = extractExpiration(token); //suppose expiration is 5:00pm
		 Date currentDate = new Date(); //current time is 6:30pm
		 
		 return currentDate.after(expiration); // here it will check the is current time is after expiration if yes retursn the true then token is expired
	}
	
	//here we are validationg the token is valid or not
	//for that we need to check two things 1.user from the payloadn is same from the db 2.does token is expired or not.
	public boolean isTokenValid(String token, UserDetails userdetails) {
		String username = extractUsername(token);
		return (username.equals(userdetails.getUsername()) && !isTokenExpired(token));

	}
	
}
