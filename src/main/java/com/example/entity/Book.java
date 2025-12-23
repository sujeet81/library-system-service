package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "books", uniqueConstraints = {@UniqueConstraint(columnNames = "isbn")})
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false,length = 100)
    private String author;

    @Column(nullable = false, unique = true, length = 20)
    private String isbn;

    @Column(name = "published_date", nullable = false, updatable = false)
    private LocalDate publishedDate;

    @PrePersist
    public void prePersist() {
        this.publishedDate = LocalDate.now();
    }

}
