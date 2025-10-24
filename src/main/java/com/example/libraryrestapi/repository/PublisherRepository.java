package com.example.libraryrestapi.repository;
import com.example.libraryrestapi.domain.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PublisherRepository extends JpaRepository<Publisher, Long> {}
