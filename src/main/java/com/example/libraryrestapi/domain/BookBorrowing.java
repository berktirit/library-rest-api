package com.example.libraryrestapi.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor
public class BookBorrowing extends BaseEntity {
    @NotBlank
    private String borrowerName;

    @NotBlank @Email
    private String borrowerEmail;

    @NotNull
    private LocalDate borrowingDate;

    private LocalDate returnDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
}
