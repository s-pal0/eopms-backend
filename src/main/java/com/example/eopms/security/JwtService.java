package com.example.eopms.security;

import com.example.eopms.constant.AppConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET_KEY = "myverystrongsecretkeymyverystrongsecretkey";

    private Key getSignInKey() {
//        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
//        return Keys.hmacShaKeyFor(keyBytes);
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(String email) {
        System.out.println("Generate Token: " + getSignInKey());
        return Jwts
                .builder()
                .setSubject(email)
                .setIssuedAt( new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60)
                )
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractEmail(String token) {
//        System.out.println("Extract Email Token: " + accessToken);
        return extractAllClaims(token)
                .getSubject();
    }

//    private boolean isTokenExpired(String token) {
//        return extractAllClaims(token)
//                .getExpiration()
//                .before(new Date());
//    }

    public boolean isTokenValid(String token, String email) {
        return email
                .equals(extractEmail(token));
    }

}
