package com.example.caniserveproject.handler;


import com.example.caniserveproject.dto.AuthResponse;
import com.example.caniserveproject.services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class Oauth02handler extends SimpleUrlAuthenticationSuccessHandler {
    private final AuthService authServices;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        String email = oAuth2User.getAttribute("email");
        String firstName = oAuth2User.getAttribute("given_name");
        String lastName = oAuth2User.getAttribute("family_name");

        // Fallback if user didn't enter his lastname
        if (firstName == null) firstName = "User";
        if (lastName == null) lastName = "";

        AuthResponse tokens = authServices.authenticateWithGoogle(email, firstName, lastName);

        String targetUrl = UriComponentsBuilder
                .fromUriString("https://localhost:4200/oauth2/redirect")
                .queryParam("accessToken", tokens.accessToken())
                .queryParam("refreshToken", tokens.refreshToken())
                .build()
                .toUriString();

        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }
}
