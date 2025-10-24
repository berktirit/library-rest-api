package com.example.libraryrestapi.service;

import com.example.libraryrestapi.domain.*;
import com.example.libraryrestapi.dto.book.BookCreateDto;
import com.example.libraryrestapi.dto.borrowing.BorrowCreateDto;
import com.example.libraryrestapi.dto.borrowing.BorrowReturnDto;
import com.example.libraryrestapi.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service @RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepo;
    private final AuthorRepository authorRepo;
    private final PublisherRepository publisherRepo;
    private final CategoryRepository categoryRepo;
    private final BookBorrowingRepository borrowingRepo;

    @Transactional
    public Book create(BookCreateDto dto){
        Book b = new Book();
        b.setName(dto.getName());
        b.setPublicationYear(dto.getPublicationYear());
        b.setStock(dto.getStock()==null?0:dto.getStock());
        b.setAuthor(authorRepo.findById(dto.getAuthorId()).orElseThrow());
        b.setPublisher(publisherRepo.findById(dto.getPublisherId()).orElseThrow());
        if (dto.getCategoryIds()!=null && !dto.getCategoryIds().isEmpty()){
            b.setCategories(new HashSet<>(categoryRepo.findAllById(dto.getCategoryIds())));
        }
        return bookRepo.save(b);
    }

    @Transactional
    public BookBorrowing borrow(Long bookId, BorrowCreateDto dto){
        Book book = bookRepo.findById(bookId).orElseThrow();
        if (book.getStock()==null || book.getStock()<=0) {
            throw new IllegalStateException("Stock yok");
        }
        book.setStock(book.getStock()-1);

        BookBorrowing br = new BookBorrowing();
        br.setBook(book);
        br.setBorrowerName(dto.getBorrowerName());
        br.setBorrowerEmail(dto.getBorrowerEmail());
        br.setBorrowingDate(dto.getBorrowingDate());
        return borrowingRepo.save(br);
    }

    @Transactional
    public BookBorrowing returnBook(Long borrowingId, BorrowReturnDto dto){
        BookBorrowing br = borrowingRepo.findById(borrowingId).orElseThrow();
        if (br.getReturnDate()==null){
            br.setReturnDate(dto.getReturnDate());
            Book book = br.getBook();
            book.setStock((book.getStock()==null?0:book.getStock())+1);
        }
        return br;
    }
}
