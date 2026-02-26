package com.example.dddlibrary.catalog.application;

import com.example.dddlibrary.catalog.domain.model.Book;
import com.example.dddlibrary.catalog.domain.model.Isbn;
import com.example.dddlibrary.catalog.domain.repository.BookRepository;
import com.example.dddlibrary.catalog.domain.service.BookInformation;
import com.example.dddlibrary.catalog.domain.service.IsbnSearchService;
import lombok.AllArgsConstructor;

@UseCase
@AllArgsConstructor
public class AddBookToCatalogUseCase {

    private final IsbnSearchService bookSearchService;
    private final BookRepository bookRepository;

    public void execute(Isbn isbn) {
        BookInformation bookInformation = bookSearchService.search(isbn);
        bookRepository.save(new Book(isbn, bookInformation.title()));
    }
}
