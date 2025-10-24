package com.example.libraryrestapi.repository;
import com.example.libraryrestapi.domain.Author;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AuthorRepository extends JpaRepository<Author, Long> {}
