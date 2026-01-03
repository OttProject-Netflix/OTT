package com.ott.netflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ott.netflix.entity.MovieType;

public interface MovieTypeRepository extends JpaRepository<MovieType, Long>{

}
