package com.example.steel.controller;

import com.example.steel.common.Result;
import com.example.steel.dto.OrderSimulationRequest;
import com.example.steel.dto.SimulationResult;
import com.example.steel.service.OrderSimulationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderSimulationController {
    
    @Autowired
    private OrderSimulationService orderSimulationService;
    
    @PostMapping("/simulate")
    public Result<SimulationResult> simulate(@RequestBody @Validated OrderSimulationRequest request) {
        SimulationResult result = orderSimulationService.simulate(request);
        return Result.success(result);
    }
}
