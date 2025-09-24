package com.example.dating_app.controller;

import com.example.dating_app.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
//import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
//import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
//import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
//import org.springframework.security.oauth2.core.oidc.user.OidcUser;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {

//    @GetMapping("/me")
//    public Map<String, Object> me(@AuthenticationPrincipal OAuth2User principal) {
//        return principal.getAttributes();
//    }

    @Autowired
    private JwtService jwtService;

//    @Autowired
//    private OAuth2AuthorizedClientService authorizedClientService;


//    @GetMapping("/me")
//    public Map<String, Object> me(
//            @AuthenticationPrincipal OAuth2User principal,
//            @RegisteredOAuth2AuthorizedClient OAuth2AuthorizedClient authorizedClient) {
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("attributes", principal.getAttributes());
//        response.put("accessToken", authorizedClient.getAccessToken().getTokenValue());
//        return response;
//    }

//    @GetMapping("/me")
//    public ResponseEntity<Map<String, String>> me(@AuthenticationPrincipal OidcUser user,OAuth2AuthenticationToken authentication) {
//        if (user == null) {
//            return ResponseEntity.status(401).body(Map.of("error", "Not authenticated"));
//        }
//
//        // 1. Get the authorized client for this user
//        OAuth2AuthorizedClient client = authorizedClientService.loadAuthorizedClient(
//                authentication.getAuthorizedClientRegistrationId(),
//                authentication.getName()
//        );
//
//        if (client == null) {
//            return ResponseEntity.status(401).body(Map.of("error", "No OAuth2 client found"));
//        }
//
//        // 2. Get the access token and its expiry
//        var accessToken = client.getAccessToken();
//        Instant expiresAt = accessToken.getExpiresAt(); // <-- Expiry from Google
//        long expiresInSeconds = expiresAt.getEpochSecond() - Instant.now().getEpochSecond();
//        String jwt = jwtService.generateToken(user.getEmail(),expiresAt); // generate JWT
//        return ResponseEntity.ok(Map.of(
//                "email", user.getEmail(),
//                "name", user.getFullName(),
//                "jwt", jwt
//        ));
//    }

}
