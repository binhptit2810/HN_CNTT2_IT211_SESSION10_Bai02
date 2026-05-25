package com.attraction.session10_bai02.repository;

import com.attraction.session10_bai02.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository
        extends JpaRepository<UserAccount, Long> {

    Optional<UserAccount> findByUserId(Long userId);
}