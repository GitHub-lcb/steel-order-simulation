package com.example.steel.controller;

import com.example.steel.common.Result;
import com.example.steel.entity.Region;
import com.example.steel.service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/regions")
public class RegionController {
    
    @Autowired
    private RegionService regionService;
    
    @GetMapping
    public Result<List<Region>> list() {
        return Result.success(regionService.list());
    }
    
    @GetMapping("/{id}")
    public Result<Region> getById(@PathVariable Integer id) {
        return Result.success(regionService.getById(id));
    }
    
    @PostMapping
    public Result<Boolean> save(@RequestBody Region region) {
        return Result.success(regionService.save(region));
    }
    
    @PutMapping("/{id}")
    public Result<Boolean> update(@PathVariable Integer id, @RequestBody Region region) {
        region.setId(id);
        return Result.success(regionService.updateById(region));
    }
    
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Integer id) {
        return Result.success(regionService.removeById(id));
    }
}
