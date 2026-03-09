package com.chapter.trazability.application.handler;

import com.chapter.trazability.application.dto.request.TrazabilityRequestDto;
import com.chapter.trazability.application.dto.response.EmployeeEfficiencyDto;
import com.chapter.trazability.application.dto.response.OrderEfficiencyDto;
import com.chapter.trazability.application.dto.response.TrazabilityResponseDto;

import java.util.List;

public interface ITrazabilityHandler {
    void saveLog(TrazabilityRequestDto dto);
    List<TrazabilityResponseDto> getLogsByClientId(Integer clientId);
    List<OrderEfficiencyDto> getOrdersEfficiency(Integer restaurantId);
    List<EmployeeEfficiencyDto> getEmployeesEfficiency(Integer restaurantId);
}
