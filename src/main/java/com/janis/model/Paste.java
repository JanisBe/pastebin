package com.janis.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import java.time.LocalDateTime;

@Entity
public class Paste extends PanacheEntity {
    public String title;

    @Column(columnDefinition = "TEXT")
    public String content;

    public LocalDateTime createdAt = LocalDateTime.now();
}