package com.example.dddlibrary.catalog.infrastructure.persistance;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
public class CopyEntity {
    @Id
    private UUID id;
    private String barCode;
    private UUID bookId;
}
