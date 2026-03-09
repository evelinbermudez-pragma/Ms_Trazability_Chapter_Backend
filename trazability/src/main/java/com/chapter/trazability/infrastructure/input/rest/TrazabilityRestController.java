package com.chapter.trazability.infrastructure.input.rest;

import com.chapter.trazability.application.dto.request.TrazabilityRequestDto;
import com.chapter.trazability.application.dto.response.EmployeeEfficiencyDto;
import com.chapter.trazability.application.dto.response.OrderEfficiencyDto;
import com.chapter.trazability.application.dto.response.TrazabilityResponseDto;
import com.chapter.trazability.application.handler.ITrazabilityHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/traceability")
@RequiredArgsConstructor
public class TrazabilityRestController {

    private final ITrazabilityHandler traceabilityHandler;

    @PostMapping
    public ResponseEntity<Void> saveLog(
            @RequestBody TrazabilityRequestDto dto) {
        traceabilityHandler.saveLog(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<TrazabilityResponseDto>> getLogsByClientId(
            @PathVariable Integer clientId) {
        return ResponseEntity.ok(
                traceabilityHandler.getLogsByClientId(clientId));
    }
    @GetMapping("/efficiency/orders/{restaurantId}")
    public ResponseEntity<List<OrderEfficiencyDto>> getOrdersEfficiency(
            @PathVariable Integer restaurantId) {
        return ResponseEntity.ok(traceabilityHandler.getOrdersEfficiency(restaurantId));
    }

    @GetMapping("/efficiency/employees/{restaurantId}")
    public ResponseEntity<List<EmployeeEfficiencyDto>> getEmployeesEfficiency(
            @PathVariable Integer restaurantId) {
        return ResponseEntity.ok(traceabilityHandler.getEmployeesEfficiency(restaurantId));
    }
}
