package com.example.steel.controller;

import com.example.steel.common.Result;
import com.example.steel.entity.SteelCategory;
import com.example.steel.service.SteelCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/steel-categories")
public class SteelCategoryController {
    
    @Autowired
    private SteelCategoryService steelCategoryService;
    
    @GetMapping
    public Result<List<SteelCategory>> list() {
        return Result.success(steelCategoryService.list());
    }
    
    @GetMapping("/{id}")
    public Result<SteelCategory> getById(@PathVariable Integer id) {
        return Result.success(steelCategoryService.getById(id));
    }
    
    @PostMapping
    public Result<Boolean> save(@RequestBody SteelCategory category) {
        return Result.success(steelCategoryService.save(category));
    }
    
    @PutMapping("/{id}")
    public Result<Boolean> update(@PathVariable Integer id, @RequestBody SteelCategory category) {
        category.setId(id);
        return Result.success(steelCategoryService.updateById(category));
    }
    
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Integer id) {
        return Result.success(steelCategoryService.removeById(id));
    }
}
