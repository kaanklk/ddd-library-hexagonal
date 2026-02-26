package com.example.dddlibrary.catalog.domain.model;

import lombok.Getter;
import org.springframework.util.Assert;

@Getter
public class Book {
    private BookId id;
    private String title;
    private Isbn isbn;

    public Book(Isbn isbn, String title) {
        Assert.notNull(title, "title must not be null");
        Assert.notNull(isbn, "isbn must not be null");
        this.id = new BookId();
        this.isbn = isbn;
        this.title = title;
    }
}
