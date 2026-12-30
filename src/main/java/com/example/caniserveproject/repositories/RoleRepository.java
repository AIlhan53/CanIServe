package com.example.caniserveproject.repositories;

import com.example.caniserveproject.models.RoleType;
import com.example.caniserveproject.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for {@link Role} entities.
 *
 * <p>Provides lookup of a role by its type, in addition to the standard
 * CRUD operations inherited from {@link JpaRepository}.</p>
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {

    /**
     * Retrieves a role by its type.
     *
     * @param name the role type to search for
     * @return an {@link Optional} containing the matching role, or empty if none is found
     */
    Optional<Role> findByName(RoleType name);
}