package com.example.dddlibrary.catalog.presentation.dto;

public record AddBookRequest(String isbn) {
    public AddBookRequest {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be empty");
        }
    }
}