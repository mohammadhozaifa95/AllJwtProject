package com.JwtprojectSpB.Repo;

import java.util.Optional;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.JwtprojectSpB.model.User;

@Repository
@Lazy
public interface UserRepositry extends JpaRepository<User, Long> {
   Optional<User> findByUsername(String username);
}
