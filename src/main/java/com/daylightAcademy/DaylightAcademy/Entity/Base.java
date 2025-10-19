package com.daylightAcademy.DaylightAcademy.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter

public class Base {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createDate;
    private LocalDateTime UpdateDate;

    @PrePersist
    public void onCreate() {
        createDate = LocalDateTime.now();
        UpdateDate = LocalDateTime.now();
    }
    @PreUpdate
    public void onUpdate() {
        UpdateDate = LocalDateTime.now();
    }
}
