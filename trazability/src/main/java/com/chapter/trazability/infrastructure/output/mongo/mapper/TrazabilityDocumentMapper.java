package com.chapter.trazability.infrastructure.output.mongo.mapper;

import com.chapter.trazability.domain.model.Trazability;
import com.chapter.trazability.infrastructure.output.mongo.document.TrazabilityDocument;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrazabilityDocumentMapper {
    TrazabilityDocument toDocument(Trazability trazability);
    Trazability toModel(TrazabilityDocument document);
}
