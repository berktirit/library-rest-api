package com.example.libraryrestapi.controller;

import com.example.libraryrestapi.domain.Author;
import com.example.libraryrestapi.dto.author.AuthorCreateDto;
import com.example.libraryrestapi.repository.AuthorRepository;
import com.example.libraryrestapi.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorRepository repo;
    private final AuthorService service;

    @PostMapping
    public ResponseEntity<Author> create(@Valid @RequestBody AuthorCreateDto dto){
        Author a = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(a);
    }

    @GetMapping public ResponseEntity<List<Author>> all(){ return ResponseEntity.ok(repo.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Author> one(@PathVariable Long id){
        return ResponseEntity.ok(repo.findById(id).orElseThrow());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
