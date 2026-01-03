package com.ott.netflix.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "movies")
@Data
public class Movie {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private String posterUrl;
    
    private String movieUrl;
    
    private String language;
    
    private Integer duration;
    
    private LocalDate releaseDate;

    @ManyToOne
    @JoinColumn(name = "MovieType_id")
    private MovieType movieType; // which type of movie like horror, Comedy, action
    
    @ManyToOne
    @JoinColumn(name = "contentType_id")
    private ContentType contentType;// which Content like movie, serial,web series
    
    @CreationTimestamp
    private LocalDateTime createdAt;
}
