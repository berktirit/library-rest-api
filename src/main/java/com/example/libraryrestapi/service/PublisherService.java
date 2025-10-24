package com.example.libraryrestapi.service;

import com.example.libraryrestapi.domain.Publisher;
import com.example.libraryrestapi.dto.publisher.PublisherCreateDto;
import com.example.libraryrestapi.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class PublisherService {
    private final PublisherRepository repo;

    public Publisher create(PublisherCreateDto dto){
        Publisher p = new Publisher();
        p.setName(dto.getName());
        p.setEstablishmentYear(dto.getEstablishmentYear());
        p.setAddress(dto.getAddress());
        return repo.save(p);
    }
}
