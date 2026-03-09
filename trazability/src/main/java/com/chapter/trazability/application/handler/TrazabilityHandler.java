package com.chapter.trazability.application.handler;

import com.chapter.trazability.application.dto.request.TrazabilityRequestDto;
import com.chapter.trazability.application.dto.response.EmployeeEfficiencyDto;
import com.chapter.trazability.application.dto.response.OrderEfficiencyDto;
import com.chapter.trazability.application.dto.response.TrazabilityResponseDto;
import com.chapter.trazability.application.mapper.request.TrazabilityRequestMapper;
import com.chapter.trazability.application.mapper.response.TrazabilityResponseMapper;
import com.chapter.trazability.domain.api.ITrazabilityServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TrazabilityHandler implements ITrazabilityHandler {

    private final ITrazabilityServicePort servicePort;
    private final TrazabilityRequestMapper requestMapper;
    private final TrazabilityResponseMapper responseMapper;

    @Override
    public void saveLog(TrazabilityRequestDto dto) {
        servicePort.saveLog(requestMapper.toModel(dto));
    }

    @Override
    public List<TrazabilityResponseDto> getLogsByClientId(Integer clientId) {
        return servicePort.getLogsByClientId(clientId)
                .stream()
                .map(responseMapper::toResponse)
                .toList();
    }
    @Override
    public List<OrderEfficiencyDto> getOrdersEfficiency(Integer restaurantId) {
        return servicePort.getOrdersEfficiency(restaurantId);
    }

    @Override
    public List<EmployeeEfficiencyDto> getEmployeesEfficiency(Integer restaurantId) {
        return servicePort.getEmployeesEfficiency(restaurantId);
    }
}
