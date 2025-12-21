package com.ott.netflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ott.netflix.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
