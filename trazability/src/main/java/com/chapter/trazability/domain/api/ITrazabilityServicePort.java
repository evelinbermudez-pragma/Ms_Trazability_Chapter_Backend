package com.chapter.trazability.domain.api;

import com.chapter.trazability.application.dto.response.EmployeeEfficiencyDto;
import com.chapter.trazability.application.dto.response.OrderEfficiencyDto;
import com.chapter.trazability.domain.model.Trazability;

import java.util.List;

public interface ITrazabilityServicePort {
    void saveLog(Trazability trazability);
    List<Trazability> getLogsByClientId(Integer clientId);
    List<OrderEfficiencyDto> getOrdersEfficiency(Integer restaurantId);
    List<EmployeeEfficiencyDto> getEmployeesEfficiency(Integer restaurantId);
}
