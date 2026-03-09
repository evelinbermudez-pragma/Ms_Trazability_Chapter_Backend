package com.chapter.trazability.infrastructure.output.mongo.document;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "traceability")
@Getter
@Setter
public class TrazabilityDocument {
    @Id
    private String id;
    private Integer orderId;
    private Integer clientId;
    private Integer employeeId;
    private String previousStatus;
    private String newStatus;
    private LocalDateTime date;
    private Integer restaurantId;
}
