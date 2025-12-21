package com.ott.netflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ott.netflix.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
