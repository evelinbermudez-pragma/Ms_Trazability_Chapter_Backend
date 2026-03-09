package com.chapter.trazability.application.dto.request;

import lombok.Data;

@Data
public class TrazabilityRequestDto {
    private Integer orderId;
    private Integer clientId;
    private Integer employeeId;
    private String previousStatus;
    private String newStatus;
    private Integer restaurantId;
}
