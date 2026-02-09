package com.parul;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;

import com.parul.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MySimpleUrlAuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
	
	private AuthService authService;
	public MySimpleUrlAuthenticationSuccessHandler(String defaultTargetUrl, AuthService authService) {
		super.setDefaultTargetUrl(defaultTargetUrl);
		this.authService = authService;
	}
	
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		DefaultOidcUser oidcUser = (DefaultOidcUser) authentication.getPrincipal();
		authService.saveUserDetailsOnLogin(oidcUser);
		super.onAuthenticationSuccess(request, response, authentication);
	}

}
