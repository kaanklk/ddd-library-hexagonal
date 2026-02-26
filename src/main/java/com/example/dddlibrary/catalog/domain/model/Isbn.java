package com.example.dddlibrary.catalog.domain.model;

import org.apache.commons.validator.routines.ISBNValidator;

public record Isbn(String isbn) {
    private static final ISBNValidator VALIDATOR = new ISBNValidator();

    public Isbn {
        if (!VALIDATOR.isValid(isbn)) {
            throw new IllegalArgumentException("invalid isbn: " + isbn);
        }
    }
}
