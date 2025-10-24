package com.example.libraryrestapi.repository;
import com.example.libraryrestapi.domain.BookBorrowing;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookBorrowingRepository extends JpaRepository<BookBorrowing, Long> {}
