package com.ott.netflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ott.netflix.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
