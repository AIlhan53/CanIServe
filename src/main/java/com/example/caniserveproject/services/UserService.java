package com.example.caniserveproject.services;

import com.example.caniserveproject.models.User;
import com.example.caniserveproject.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /**
     * Loads a user by their username (email) for Spring Security authentication.
     *
     * @param username the email address used as the authentication username
     * @return the Spring Security {@link UserDetails} built from the matching user
     * @throws UsernameNotFoundException if no user matches the given username
     */
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findUserByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found : " + username));
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .disabled(!user.isActive())
                .roles(user.getRole().getName().name())
                .build();
    }
}
