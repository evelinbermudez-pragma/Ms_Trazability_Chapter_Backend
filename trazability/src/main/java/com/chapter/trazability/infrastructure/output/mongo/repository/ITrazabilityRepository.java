package com.chapter.trazability.infrastructure.output.mongo.repository;

import com.chapter.trazability.infrastructure.output.mongo.document.TrazabilityDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ITrazabilityRepository extends MongoRepository<TrazabilityDocument, String> {
    List<TrazabilityDocument> findByClientId(Integer clientId);
    List<TrazabilityDocument> findByNewStatusAndRestaurantId(String newStatus, Integer restaurantId);
    List<TrazabilityDocument> findByOrderId(Integer orderId);
    List<TrazabilityDocument> findByRestaurantId(Integer restaurantId);
}
