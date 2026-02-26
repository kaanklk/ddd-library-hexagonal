package com.example.dddlibrary.catalog.infrastructure.persistance;

import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface BookEntityRepository extends CrudRepository<BookEntity, UUID> {
}
