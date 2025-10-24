package com.example.libraryrestapi.repository;
import com.example.libraryrestapi.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category, Long> {}
