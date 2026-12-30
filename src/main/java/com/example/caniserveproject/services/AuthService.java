package com.example.caniserveproject.services;

import com.example.caniserveproject.dto.AuthResponse;
import com.example.caniserveproject.dto.CustomUserDetails;
import com.example.caniserveproject.models.Role;
import com.example.caniserveproject.models.RoleType;
import com.example.caniserveproject.models.User;
import com.example.caniserveproject.repositories.RoleRepository;
import com.example.caniserveproject.repositories.UserRepository;
import com.example.caniserveproject.utils.JWTUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

/**
 * Service handling authentication and account lifecycle operations.
 *
 * <p>Provides user login (JWT token generation), registration with
 * email-based account activation, and activation token verification.</p>
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JWTUtils jwtUtils;

    @Transactional
    public AuthResponse authenticateWithGoogle(String email, String firstName, String lastName) {
        String normalizedEmail = email.trim().toLowerCase();

        User user = userRepository.findByEmailIgnoreCase(normalizedEmail)
                .orElseGet(() -> createOAuthUser(normalizedEmail, firstName, lastName));

        UserDetails userDetails = new CustomUserDetails(user);

        return new AuthResponse(
                jwtUtils.createToken(userDetails),
                jwtUtils.createRefreshToken(userDetails)
        );
    }

    private User createOAuthUser(String email, String firstName, String lastName) {
        Role defaultRole = roleRepository.findByName(RoleType.CUSTOMER)
                .orElseThrow(() -> new IllegalStateException("Default role CUSTOMER not found in database"));

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setFirstName(firstName);
        newUser.setLastName(lastName);
        newUser.setActive(true);
        newUser.setRole(defaultRole);

        return userRepository.save(newUser);
    }
}