package com.hm.uber.uberApp.repositories;

import com.hm.uber.uberApp.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
//    Object findByEmail(String email);

    User getUserById(Long userId);

    Optional<Object> findByEmail(String username);
}
