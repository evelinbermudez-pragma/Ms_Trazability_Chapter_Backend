package com.chapter.trazability.application.mapper.response;

import com.chapter.trazability.application.dto.response.TrazabilityResponseDto;
import com.chapter.trazability.domain.model.Trazability;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrazabilityResponseMapper {
    TrazabilityResponseDto toResponse(Trazability trazability);
}
