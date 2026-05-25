package com.attraction.session10_bai02.repository;


import com.attraction.session10_bai02.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}