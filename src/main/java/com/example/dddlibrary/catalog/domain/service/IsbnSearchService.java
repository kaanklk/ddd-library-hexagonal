package com.example.dddlibrary.catalog.domain.service;

import com.example.dddlibrary.catalog.domain.model.Isbn;

public interface IsbnSearchService {
    BookInformation search(Isbn isbn);
}
