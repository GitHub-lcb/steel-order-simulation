package com.example.steel.controller;

import com.example.steel.common.Result;
import com.example.steel.entity.TransportMethod;
import com.example.steel.service.TransportMethodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transport-methods")
public class TransportMethodController {
    
    @Autowired
    private TransportMethodService transportMethodService;
    
    @GetMapping
    public Result<List<TransportMethod>> list() {
        return Result.success(transportMethodService.list());
    }
    
    @GetMapping("/{id}")
    public Result<TransportMethod> getById(@PathVariable Integer id) {
        return Result.success(transportMethodService.getById(id));
    }
    
    @PostMapping
    public Result<Boolean> save(@RequestBody TransportMethod transportMethod) {
        return Result.success(transportMethodService.save(transportMethod));
    }
    
    @PutMapping("/{id}")
    public Result<Boolean> update(@PathVariable Integer id, @RequestBody TransportMethod transportMethod) {
        transportMethod.setId(id);
        return Result.success(transportMethodService.updateById(transportMethod));
    }
    
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Integer id) {
        return Result.success(transportMethodService.removeById(id));
    }
}
