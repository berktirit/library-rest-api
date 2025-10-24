package com.example.libraryrestapi.repository;
import com.example.libraryrestapi.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByCategories_Id(Long categoryId);
}
