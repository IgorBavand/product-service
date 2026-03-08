package com.microservices.productservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Map;

@Slf4j
@Service
public class PublicKeyService {

    @Value("${auth.service.url}")
    private String authServiceUrl;

    private PublicKey cachedPublicKey;
    private final RestTemplate restTemplate = new RestTemplate();

    public PublicKey getPublicKey() {
        if (cachedPublicKey == null) {
            cachedPublicKey = fetchPublicKey();
        }
        return cachedPublicKey;
    }

    @SuppressWarnings("unchecked")
    private PublicKey fetchPublicKey() {
        try {
            log.info("Fetching public key from: {}/auth/public-key", authServiceUrl);

            // Auth Service retorna Map<String, String> com chave "publicKey"
            Map<String, String> response = restTemplate.getForObject(
                    authServiceUrl + "/auth/public-key",
                    Map.class
            );

            if (response == null || !response.containsKey("publicKey")) {
                throw new RuntimeException("Invalid response from auth service: missing 'publicKey' field");
            }

            String keyString = response.get("publicKey");
            log.debug("Public key received (length: {})", keyString.length());

            byte[] decodedKey = Base64.getDecoder().decode(keyString);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedKey);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PublicKey publicKey = keyFactory.generatePublic(keySpec);

            log.info("Public key loaded successfully");
            return publicKey;
        } catch (Exception e) {
            log.error("Failed to fetch public key from auth service", e);
            throw new RuntimeException("Failed to fetch public key from auth service", e);
        }
    }

    public void invalidateCache() {
        cachedPublicKey = null;
    }
}
