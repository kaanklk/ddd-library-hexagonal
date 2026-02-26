package com.example.dddlibrary.catalog.domain.repository;

import com.example.dddlibrary.catalog.domain.model.Book;

public interface BookRepository {
    Book save(Book book);
}
