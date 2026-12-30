package com.example.caniserveproject.repositories;

import com.example.caniserveproject.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


/**
 * Spring Data JPA repository for {@link User} entities.
 *
 * <p>Provides lookup operations by email and by club membership, in
 * addition to the standard CRUD operations inherited from {@link JpaRepository}.</p>
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Retrieves a user by their exact email address.
     *
     * @param email the email address to search for
     * @return an {@link Optional} containing the matching user, or empty if none is found
     */
    Optional<User> findUserByEmail(String email);

    /**
     * Retrieves a user by their email address, ignoring case.
     *
     * @param email the email address to search for, case-insensitively
     * @return an {@link Optional} containing the matching user, or empty if none is found
     */
    Optional<User> findByEmailIgnoreCase(String email);

}