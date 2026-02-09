package com.parul.service;

import java.net.URI;
import java.time.LocalDate;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.parul.entity.AuthUser;
import com.parul.entity.User;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final OAuth2AuthorizedClientService authorizedClientService;
    private final DbService dbService;


    private OAuth2AuthorizedClient createClient(OAuth2AuthenticationToken token){
        return
                authorizedClientService.loadAuthorizedClient(
                        token.getAuthorizedClientRegistrationId(), token.getPrincipal().getName());
    }

    private HttpHeaders createHeader(OAuth2AuthenticationToken token){
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.AUTHORIZATION,
                String.format("Bearer %s",
                        createClient(token)
                                .getAccessToken().getTokenValue()));
        return headers;
    }

    private URI getEndpoint(OAuth2AuthenticationToken token){
        return URI.create(
                createClient(token).getClientRegistration()
                        .getProviderDetails()
                        .getUserInfoEndpoint()
                        .getUri()
        );
    }
    
    
    public User saveUserDetailsOnLogin(DefaultOidcUser oidcUser){
        User user = dbService.getUserByEmail(oidcUser.getEmail());
        if (user == null) {
        	User newUser = new User();
        	newUser.setName(oidcUser.getFullName());
        	newUser.setEmail(oidcUser.getEmail());
        	newUser.setPicture(oidcUser.getPicture());
        	newUser.setAuthProvider("Google");
        	newUser.setCreationDate(LocalDate.now());
    		return dbService.saveUserAndUserHistory(newUser);
        }
        
    	dbService.loginActivities(user);
    	return user;
    }
    
    public User getUserDetails(OAuth2AuthenticationToken token){
        RestTemplate restTemplate = new RestTemplate();

        RequestEntity<String> request = new RequestEntity<>("", createHeader(token),
                HttpMethod.GET,
                getEndpoint(token));

        AuthUser authUser = restTemplate.exchange(request, AuthUser.class).getBody();
        return dbService.getUserByEmail(authUser.getEmail());
    }
}
