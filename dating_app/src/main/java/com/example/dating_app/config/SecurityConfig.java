package com.example.dating_app.config;

import com.example.dating_app.service.JwtAuthFilter;
import com.example.dating_app.service.JwtService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
//import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
//import org.springframework.security.oauth2.core.oidc.user.OidcUser;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {


//    private final OAuth2UserService customOAuth2UserService;
//
//    public SecurityConfig(OAuth2UserService customOAuth2UserService) {
//        this.customOAuth2UserService = customOAuth2UserService;
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests(auth -> auth.requestMatchers("/").permitAll()
//                        .requestMatchers("/users/**").permitAll()
//                . anyRequest().authenticated()).oauth2Login(oauth2 -> oauth2.userInfoEndpoint(userInfo -> {
//            //userInfo.userService(customOAuth2UserService);
//            userInfo.oidcUserService(customOAuth2UserService);
//        })).logout(logout -> logout.logoutSuccessUrl("/").permitAll());
//
//        return http.build();
//        }

//    private final OidcUserService customOAuth2UserService;
//    private final JwtService jwtService;
//
//    public SecurityConfig(OidcUserService customOAuth2UserService, JwtService jwtService) {
//        this.customOAuth2UserService = customOAuth2UserService;
//        this.jwtService = jwtService;
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf -> csrf.disable())
//
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/", "/login/**").permitAll()
//                        .requestMatchers("/users/**").authenticated()
//                        .anyRequest().authenticated()
//                )
//
//                .addFilterBefore(new JwtAuthFilter(jwtService), UsernamePasswordAuthenticationFilter.class)
//
//                .oauth2Login(oauth2 -> oauth2
//                        .userInfoEndpoint(userInfo -> userInfo
//                                .oidcUserService(customOAuth2UserService)
//                        )
//                        .successHandler((request, response, authentication) -> {
//                            var oidcUser = (org.springframework.security.oauth2.core.oidc.user.OidcUser) authentication.getPrincipal();
//                            String jwt = jwtService.generateToken(oidcUser.getEmail(), oidcUser.getExpiresAt());
//
//
//                            response.setStatus(HttpServletResponse.SC_OK);
//                            response.setContentType("application/json");
//                            response.getWriter().write("{\"jwt\": \"" + jwt + "\"}");
//                            response.getWriter().flush();
//                        })
//                );
//
//        return http.build();
//    }
}
