package com.example.libraryrestapi.service;

import com.example.libraryrestapi.domain.Author;
import com.example.libraryrestapi.dto.author.AuthorCreateDto;
import com.example.libraryrestapi.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository repo;

    public Author create(AuthorCreateDto dto){
        Author a = new Author();
        a.setName(dto.getName());
        a.setBirthDate(dto.getBirthDate());
        a.setCountry(dto.getCountry());
        return repo.save(a);
    }
}
