package com.chapter.trazability.infrastructure.output.mongo.adapter;

import com.chapter.trazability.domain.model.Trazability;
import com.chapter.trazability.domain.spi.ITrazabilityPersistencePort;
import com.chapter.trazability.infrastructure.output.mongo.mapper.TrazabilityDocumentMapper;
import com.chapter.trazability.infrastructure.output.mongo.repository.ITrazabilityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TrazabilityAdapter implements ITrazabilityPersistencePort {

    private final ITrazabilityRepository repository;
    private final TrazabilityDocumentMapper mapper;

    @Override
    public void saveLog(Trazability trazability) {
        repository.save(mapper.toDocument(trazability));
    }

    @Override
    public List<Trazability> getLogsByClientId(Integer clientId) {
        return repository.findByClientId(clientId)
                .stream()
                .map(mapper::toModel)
                .toList();
    }
    @Override
    public List<Trazability> getLogsByRestaurantId(Integer restaurantId) {
        return repository.findByRestaurantId(restaurantId)
                .stream()
                .map(mapper::toModel)
                .toList();
    }
}
