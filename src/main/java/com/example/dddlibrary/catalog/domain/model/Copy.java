package com.example.dddlibrary.catalog.domain.model;

import lombok.Getter;
import org.springframework.util.Assert;

@Getter
public class Copy {
    private CopyId id;
    private BarCode barCode;
    private BookId book;

    public Copy(BookId book, BarCode barCode) {
        Assert.notNull(barCode, "barCode must not be null");
        Assert.notNull(book, "book must not be null");
        this.id = new CopyId();
        this.book = book;
        this.barCode = barCode;
    }
}
