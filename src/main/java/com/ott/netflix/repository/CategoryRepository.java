package com.ott.netflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ott.netflix.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
