package com.example.dddlibrary.catalog.presentation;

import com.example.dddlibrary.catalog.application.AddBookToCatalogUseCase;
import com.example.dddlibrary.catalog.domain.model.Isbn;
import com.example.dddlibrary.catalog.presentation.dto.AddBookRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/books")
@AllArgsConstructor
public class BookController {

    private final AddBookToCatalogUseCase addBookToCatalogUseCase;

    @PostMapping
    public ResponseEntity<String> addBook(@RequestBody AddBookRequest request) {
        try {
            Isbn isbn = new Isbn(request.isbn());

            addBookToCatalogUseCase.execute(isbn);

            return ResponseEntity.status(HttpStatus.CREATED).body("Book successfully added to catalog.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An unexpected error occurred.");
        }
    }
}