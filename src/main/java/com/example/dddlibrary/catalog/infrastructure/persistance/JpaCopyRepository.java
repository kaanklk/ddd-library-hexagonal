package com.example.dddlibrary.catalog.infrastructure.persistance;

import com.example.dddlibrary.catalog.domain.model.Copy;
import com.example.dddlibrary.catalog.domain.repository.CopyRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class JpaCopyRepository implements CopyRepository {
    private final CopyEntityRepository copyEntityRepository;

    @Override
    public Copy save(Copy copy) {
        CopyEntity copyEntity = new CopyEntity(copy.getId().id(), copy.getBarCode().code(),copy.getBook().bookId());
        copyEntityRepository.save(copyEntity);
        return copy;
    }
}
