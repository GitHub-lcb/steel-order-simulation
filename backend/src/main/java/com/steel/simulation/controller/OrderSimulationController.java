package com.steel.simulation.controller;

import com.steel.simulation.service.OrderSimulationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class OrderSimulationController {

    @Autowired
    private OrderSimulationService orderSimulationService;

    @PostMapping("/simulation")
    public ResponseEntity<Map<String, Object>> simulate(@RequestBody Map<String, Object> request) {
        Long categoryId = Long.valueOf(request.get("categoryId").toString());
        Integer quantity = Integer.valueOf(request.get("quantity").toString());
        Long regionId = Long.valueOf(request.get("regionId").toString());
        Long transportId = Long.valueOf(request.get("transportId").toString());

        Map<String, Object> result = orderSimulationService.simulate(categoryId, quantity, regionId, transportId);
        return ResponseEntity.ok(result);
    }
}
