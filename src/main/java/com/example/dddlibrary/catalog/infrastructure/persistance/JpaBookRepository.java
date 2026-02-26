package com.example.dddlibrary.catalog.infrastructure.persistance;

import com.example.dddlibrary.catalog.domain.model.Book;
import com.example.dddlibrary.catalog.domain.repository.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class JpaBookRepository implements BookRepository {
    private final BookEntityRepository bookEntityRepository;

    @Override
    public Book save(Book book) {
        BookEntity entity = new BookEntity(book.getId().bookId(), book.getTitle(), book.getIsbn().isbn());
        bookEntityRepository.save(entity);
        return book;
    }
}
