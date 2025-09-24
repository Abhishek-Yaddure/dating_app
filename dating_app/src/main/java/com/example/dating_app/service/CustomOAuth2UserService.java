package com.example.dating_app.service;

//import com.example.dating_app.entity.Users;
//import com.example.dating_app.repository.UserRepo;
//import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
//import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
//import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
//import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
//import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
//import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
//import org.springframework.security.oauth2.core.oidc.user.OidcUser;
//import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;

//@Service
//public class CustomOAuth2UserService extends OidcUserService {

//    private final UserRepo userRepository;
//
//    public CustomOAuth2UserService(UserRepo userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    @Override
//    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
//        // Step 1: Delegate to DefaultOAuth2UserService to get user info from provider
//        OidcUserService delegate = new OidcUserService();
//        OidcUser oidcUser = delegate.loadUser(userRequest);
//
//        // Extract attributes and save user as before
//        Map<String, Object> attributes = oidcUser.getAttributes();
//        String email = (String) attributes.get("email");
//        String name = (String) attributes.get("name");
//        String provider = userRequest.getClientRegistration().getRegistrationId();
//        String providerId = (String) attributes.get("sub");
//
//        Users user = userRepository.findByEmail(email)
//                .orElseGet(Users::new);
//
//        user.setEmail(email);
//        user.setName(name);
//        user.setProvider(provider);
//        user.setProviderId(providerId);
//        user.setCreatedAt(java.time.LocalDateTime.now());
//        userRepository.save(user);
//
//        return oidcUser;
//    }
//}
