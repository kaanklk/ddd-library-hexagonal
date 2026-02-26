package com.example.dddlibrary.catalog.domain.model;

import org.springframework.util.Assert;

import java.util.UUID;

public record CopyId(UUID id) {

    public CopyId {
        Assert.notNull(id,"bookId must not be null");
    }

    public CopyId() {
        this(UUID.randomUUID());
    }
}
