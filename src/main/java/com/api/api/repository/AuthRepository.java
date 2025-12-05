package com.api.api.repository;

import com.api.api.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepository extends JpaRepository<User, String> {
    boolean existsByEmailId(String emailId);

    User findByEmailId(String email);
}
