package com.chapter.trazability.domain.usecase;

import com.chapter.trazability.application.dto.response.EmployeeEfficiencyDto;
import com.chapter.trazability.application.dto.response.OrderEfficiencyDto;
import com.chapter.trazability.domain.api.ITrazabilityServicePort;
import com.chapter.trazability.domain.model.Trazability;
import com.chapter.trazability.domain.spi.ITrazabilityPersistencePort;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TrazabilityUseCase implements ITrazabilityServicePort {

    private final ITrazabilityPersistencePort persistencePort;

    public TrazabilityUseCase(ITrazabilityPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    @Override
    public void saveLog(Trazability trazability) {
        trazability.setDate(LocalDateTime.now());
        persistencePort.saveLog(trazability);
    }

    @Override
    public List<Trazability> getLogsByClientId(Integer clientId) {
        return persistencePort.getLogsByClientId(clientId);
    }
    @Override
    public List<OrderEfficiencyDto> getOrdersEfficiency(Integer restaurantId) {
        List<Trazability> logs = persistencePort.getLogsByRestaurantId(restaurantId);

        // agrupa logs por orderId
        Map<Integer, List<Trazability>> byOrder = logs.stream()
                .filter(t -> t.getOrderId() != null)
                .collect(Collectors.groupingBy(Trazability::getOrderId));

        List<OrderEfficiencyDto> result = new ArrayList<>();
        for (Map.Entry<Integer, List<Trazability>> entry : byOrder.entrySet()) {
            // busca log PENDING (inicio) y DELIVERED (fin)
            Optional<Trazability> start = entry.getValue().stream()
                    .filter(t -> t.getNewStatus().equals("PENDING")).findFirst();
            Optional<Trazability> end = entry.getValue().stream()
                    .filter(t -> t.getNewStatus().equals("DELIVERED")).findFirst();

            if (start.isPresent() && end.isPresent()) {
                Duration duration = Duration.between(start.get().getDate(), end.get().getDate());
                OrderEfficiencyDto dto = new OrderEfficiencyDto();
                dto.setOrderId(entry.getKey());
                dto.setDuration(duration.toMinutes() + " minutos");
                result.add(dto);
            }
        }
        return result;
    }

    @Override
    public List<EmployeeEfficiencyDto> getEmployeesEfficiency(Integer restaurantId) {
        List<Trazability> logs = persistencePort.getLogsByRestaurantId(restaurantId);

        // agrupa por empleado
        Map<Integer, List<Trazability>> byEmployee = logs.stream()
                .filter(t -> t.getEmployeeId() != null)
                .filter(t -> t.getOrderId() != null)
                .collect(Collectors.groupingBy(Trazability::getEmployeeId));

        List<EmployeeEfficiencyDto> result = new ArrayList<>();
        for (Map.Entry<Integer, List<Trazability>> entry : byEmployee.entrySet()) {
            Map<Integer, List<Trazability>> byOrder = entry.getValue().stream()
                    .collect(Collectors.groupingBy(Trazability::getOrderId));

            long totalMinutes = 0;
            int count = 0;
            for (List<Trazability> orderLogs : byOrder.values()) {
                Optional<Trazability> start = orderLogs.stream()
                        .filter(t -> t.getNewStatus().equals("IN_PREPARATION")).findFirst();
                Optional<Trazability> end = orderLogs.stream()
                        .filter(t -> t.getNewStatus().equals("DELIVERED")).findFirst();
                if (start.isPresent() && end.isPresent()) {
                    totalMinutes += Duration.between(start.get().getDate(), end.get().getDate()).toMinutes();
                    count++;
                }
            }

            if (count > 0) {
                EmployeeEfficiencyDto dto = new EmployeeEfficiencyDto();
                dto.setEmployeeId(entry.getKey());
                dto.setAverageDuration((totalMinutes / count) + " minutos");
                result.add(dto);
            }
        }
        return result;
    }
}
