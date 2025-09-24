package com.example.dating_app.service;
//import com.nimbusds.oauth2.sdk.auth.Secret;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class JwtService {

    private final String SECRET = "delkfheifjpfwlfhwiuioflkoifejfieofkfp"; // Use env variable in real project

//    public String generateToken(String username,Instant expiresAt) {
//        System.out.println("Generating token for " + username + " expiring at " + expiresAt);
//        return Jwts.builder()
//                .setSubject(username)
//                .setIssuedAt(new Date())
////                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
//                .setExpiration(Date.from(expiresAt))
//                .signWith(SignatureAlgorithm.HS256, SECRET.getBytes())
//                .compact();
//    }
//
//    public String extractUsername(String token) {
//        return getClaims(token).getSubject();
//    }
//
//    public boolean validateToken(String token) {
//        return getClaims(token).getExpiration().after(new Date());
//    }
//
//    private Claims getClaims(String token) {
//        return Jwts.parser()
//                .setSigningKey(SECRET.getBytes())
//                .parseClaimsJws(token)
//                .getBody();
//    }
}
