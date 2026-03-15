package com.hoanglinh.spring_boot_template.mappers;

import com.hoanglinh.spring_boot_template.dto.VocabularyRequest;
import com.hoanglinh.spring_boot_template.dto.VocabularyResponse;
import com.hoanglinh.spring_boot_template.models.Vocabulary;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface VocabularyMapper {

    VocabularyResponse toResponse(Vocabulary entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Vocabulary toEntity(VocabularyRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(VocabularyRequest request, @MappingTarget Vocabulary entity);
}
