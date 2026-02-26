package com.example.dddlibrary.catalog.infrastructure.persistance;

import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface CopyEntityRepository extends CrudRepository<CopyEntity, UUID> {
}
