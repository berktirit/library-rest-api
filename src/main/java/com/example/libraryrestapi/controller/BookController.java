package com.example.libraryrestapi.controller;

import com.example.libraryrestapi.domain.Book;
import com.example.libraryrestapi.domain.BookBorrowing;
import com.example.libraryrestapi.dto.book.BookCreateDto;
import com.example.libraryrestapi.dto.borrowing.BorrowCreateDto;
import com.example.libraryrestapi.dto.borrowing.BorrowReturnDto;
import com.example.libraryrestapi.repository.BookRepository;
import com.example.libraryrestapi.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService svc;
    private final BookRepository repo;

    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookCreateDto dto){
        Book b = svc.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(b);
    }

    @GetMapping public ResponseEntity<List<Book>> all(){ return ResponseEntity.ok(repo.findAll()); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/borrow")
    public ResponseEntity<BookBorrowing> borrow(@PathVariable Long id, @Valid @RequestBody BorrowCreateDto dto){
        BookBorrowing br = svc.borrow(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(br);
    }

    @PostMapping("/borrowings/{borrowingId}/return")
    public ResponseEntity<BookBorrowing> returnBook(@PathVariable Long borrowingId, @Valid @RequestBody BorrowReturnDto dto){
        return ResponseEntity.ok(svc.returnBook(borrowingId, dto));
    }
}
