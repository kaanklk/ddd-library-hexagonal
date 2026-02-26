package com.example.dddlibrary.catalog.infrastructure.persistance;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class BookEntity {
    @Id
    private UUID id;
    private String title;
    private String isbn;
}
