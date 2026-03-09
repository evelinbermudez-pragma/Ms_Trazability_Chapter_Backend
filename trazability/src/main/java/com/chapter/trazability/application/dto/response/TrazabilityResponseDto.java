package com.chapter.trazability.application.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TrazabilityResponseDto {
    private String id;
    private Integer orderId;
    private Integer clientId;
    private Integer employeeId;
    private String previousStatus;
    private String newStatus;
    private LocalDateTime date;
    private Integer restaurantId;
}
