package com.example.dddlibrary.catalog.infrastructure.external;

import com.example.dddlibrary.catalog.domain.service.BookInformation;
import com.example.dddlibrary.catalog.domain.service.IsbnSearchService;
import com.example.dddlibrary.catalog.domain.model.Isbn;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class BookSearchService implements IsbnSearchService {
    private final RestClient restClient;

    public BookSearchService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://openlibrary.org/")
                .build();
    }

    public BookInformation search(Isbn isbn) {
        OpenLibraryIsbnSearchResult result = restClient.get().uri("isbn/{isbn}.json",isbn.isbn())
                .retrieve()
                .body(OpenLibraryIsbnSearchResult.class);
        return new BookInformation(result.title());
    }
}
