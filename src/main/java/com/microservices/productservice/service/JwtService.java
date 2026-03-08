package com.microservices.productservice.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.security.PublicKey;
import java.util.List;

@Service
public class JwtService {

    private final PublicKeyService publicKeyService;

    public JwtService(PublicKeyService publicKeyService) {
        this.publicKeyService = publicKeyService;
    }

    public Claims validateToken(String token) throws JwtException {
        PublicKey publicKey = publicKeyService.getPublicKey();
        return Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractSubject(Claims claims) {
        return claims.getSubject();
    }

    @SuppressWarnings("unchecked")
    public List<String> extractPermissions(Claims claims) {
        return (List<String>) claims.get("permissions");
    }

    public boolean isTokenValid(String token) {
        try {
            validateToken(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
