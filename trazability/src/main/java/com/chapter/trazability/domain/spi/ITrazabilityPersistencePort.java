package com.chapter.trazability.domain.spi;

import com.chapter.trazability.domain.model.Trazability;

import java.util.List;

public interface ITrazabilityPersistencePort {
    void saveLog(Trazability trazability);
    List<Trazability> getLogsByClientId(Integer clientId);
    List<Trazability> getLogsByRestaurantId(Integer restaurantId);
}
