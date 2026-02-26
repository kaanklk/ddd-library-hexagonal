package com.example.dddlibrary.catalog.application;

import com.example.dddlibrary.catalog.domain.model.BarCode;
import com.example.dddlibrary.catalog.domain.model.BookId;
import com.example.dddlibrary.catalog.domain.model.Copy;
import com.example.dddlibrary.catalog.domain.repository.CopyRepository;
import lombok.AllArgsConstructor;

@UseCase
@AllArgsConstructor
public class RegisterBookCopyUseCase {

    private final CopyRepository copyRepository;

    public void execute(BookId bookId, BarCode barCode) {
        copyRepository.save(new Copy(bookId,barCode));
    }

}
