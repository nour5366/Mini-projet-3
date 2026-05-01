package com.nour.users.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.nour.users.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    Optional<User> findByEmail(String email);
}
