package com.socialAuth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface AuthRepo extends JpaRepository<MyUser, Long> {
    boolean existsByUserEmail(String userEmail);
    Optional<MyUser> findByUserName(String userName);
}
