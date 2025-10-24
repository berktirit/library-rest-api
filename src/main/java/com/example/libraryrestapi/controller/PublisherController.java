package com.example.libraryrestapi.controller;

import com.example.libraryrestapi.domain.Publisher;
import com.example.libraryrestapi.dto.publisher.PublisherCreateDto;
import com.example.libraryrestapi.dto.publisher.PublisherResponseDto;
import com.example.libraryrestapi.repository.PublisherRepository;
import com.example.libraryrestapi.service.PublisherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
@RequiredArgsConstructor
public class PublisherController {
    private final PublisherRepository repo;
    private final PublisherService service;

    @PostMapping
    public ResponseEntity<Publisher> create(@Valid @RequestBody PublisherCreateDto dto){
        Publisher p = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(p);
    }

    @GetMapping
    public ResponseEntity<List<PublisherResponseDto>> all(){
        var list = repo.findAll().stream()
                .map(p -> new PublisherResponseDto(p.getId(), p.getName(), p.getEstablishmentYear()))
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> one(@PathVariable Long id){
        Publisher p = repo.findById(id).orElseThrow();
        return ResponseEntity.ok(new PublisherResponseDto(p.getId(), p.getName(), p.getEstablishmentYear()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
