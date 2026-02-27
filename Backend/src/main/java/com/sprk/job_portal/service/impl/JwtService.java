package com.sprk.job_portal.service.impl;

import com.sprk.job_portal.dto.LoginDto;
import com.sprk.job_portal.dto.UserDto;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.validation.constraints.NotBlank;
import jakarta.websocket.Decoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${spring.secret}")
    public String secret;

    public String generateToken(LoginDto loginDto,String role){
        Map<String,Object>claims=new HashMap<>();
        claims.put("role",role);
        return createToken(claims,loginDto.getEmail());

    }

    private String createToken(Map<String, Object> claims, @NotBlank(message = "Email cannot be empty") String email) {
        return Jwts.builder()
                .subject(email)
                .signWith(generateSignupKey())
                .claims(claims)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*60))
                .compact();
    }

    private SecretKey generateSignupKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    public <T>T extractClaims(String token, Function<Claims,T>claimsresolver){
        final Claims claims=extractAllClaims(token);
        return claimsresolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(generateSignupKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUserName(String token){
        return extractClaims(token,Claims::getSubject);
    }

    public Date extractExpiration(String token){
        return extractClaims(token,Claims::getExpiration);
    }
    public boolean isExpire(String token){
        return extractExpiration(token).before(new Date());
    }

    public String extractRole(String token){
        return extractAllClaims(token).get("role", String.class);
    }

    public boolean validateToken(String token, UserDetails userDetails){
        final String email=extractUserName(token);
        return (email.equals(userDetails.getUsername())&&!isExpire(token));
    }


}
