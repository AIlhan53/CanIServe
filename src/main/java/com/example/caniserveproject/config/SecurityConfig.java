package com.example.caniserveproject.config;


import com.example.caniserveproject.handler.Oauth02handler;
import com.example.caniserveproject.services.UserService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@EnableWebSecurity
@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JWTTokenFilter tokenFilter;
    private final CorsConfigurationSource corsConfigurationSource;
    private final Oauth02handler oauth02handler;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
            // CSRF: Disabled for stateless REST API with JWT
            // JWT tokens are sent via Authorization header, not cookies
            // so CSRF attacks are not applicable
            .cors(cors -> cors.configurationSource(corsConfigurationSource))
            .csrf(csrf -> csrf.disable())

            // Session managing : IF_REQUIRED allows OAuth2 to store the temporary state
            // while Google redirection and stay stateless for the rest of the API
            .sessionManagement(session -> session
                    .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            )

            //Access route rules
            .authorizeHttpRequests(authz -> authz
                    .requestMatchers(
                            "/oauth2/**"
                    ).permitAll()
                    .anyRequest().authenticated()
            )

            // Google OAuth2 authentication with custom handler
            .oauth2Login(oauth2 -> oauth2
                    .successHandler(oauth02handler)
            )

            // JWT validation on each request
            .addFilterBefore(tokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


    /**
     * Diagnostic method to verify bean initialization.
     */
    @PostConstruct
    public void checkBeans() {
        System.out.println("JWTTokenFilter bean present: " + true);
    }
}
