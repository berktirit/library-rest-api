package com.example.libraryrestapi.controller;

import com.example.libraryrestapi.domain.Category;
import com.example.libraryrestapi.dto.category.CategoryCreateDto;
import com.example.libraryrestapi.repository.CategoryRepository;
import com.example.libraryrestapi.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryRepository repo;
    private final CategoryService service;

    @PostMapping
    public ResponseEntity<Category> create(@Valid @RequestBody CategoryCreateDto dto){
        Category c = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(c);
    }

    @GetMapping public ResponseEntity<List<Category>> all(){ return ResponseEntity.ok(repo.findAll()); }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        String msg = service.delete(id);
        return ResponseEntity.ok(msg);
    }
}
