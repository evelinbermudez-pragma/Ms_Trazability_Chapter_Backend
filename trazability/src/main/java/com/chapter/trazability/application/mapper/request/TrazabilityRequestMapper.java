package com.chapter.trazability.application.mapper.request;

import com.chapter.trazability.application.dto.request.TrazabilityRequestDto;
import com.chapter.trazability.domain.model.Trazability;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrazabilityRequestMapper {
    Trazability toModel(TrazabilityRequestDto dto);
}
