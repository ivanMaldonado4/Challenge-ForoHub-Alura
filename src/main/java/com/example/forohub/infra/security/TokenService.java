package com.example.forohub.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public String generarToken(Authentication authentication){

        return JWT.create()
                .withSubject(authentication.getName())
                .withExpiresAt(
                        Instant.now().plus(expiration, ChronoUnit.MILLIS)
                )
                .sign(Algorithm.HMAC256(secret));
    }

    public String getSubject(String token){

        return JWT.require(Algorithm.HMAC256(secret))
                .build()
                .verify(token)
                .getSubject();
    }
}