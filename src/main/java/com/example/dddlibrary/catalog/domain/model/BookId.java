package com.example.dddlibrary.catalog.domain.model;

import org.springframework.util.Assert;

import java.util.UUID;

public record BookId(UUID bookId) {

    public BookId {
        Assert.notNull(bookId,"bookId must not be null");
    }

    public BookId() {
        this(UUID.randomUUID());
    }
}
