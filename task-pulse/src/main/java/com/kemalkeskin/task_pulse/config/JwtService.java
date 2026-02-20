package com.kemalkeskin.task_pulse.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private static  final String SECRET_KEY= "";

    public String extractUserName(String token) {
        return  null;

    }

    private Claims extractsAllClaims(String token){
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws()
                .getBody();
    }
}
