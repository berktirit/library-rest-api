package com.example.libraryrestapi.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter; import lombok.Setter;

import java.util.Set;

@Getter @Setter
public class BookCreateDto {
    @NotBlank private String name;
    private Integer publicationYear;
    private Integer stock = 0;
    @NotNull private Long authorId;
    @NotNull private Long publisherId;
    private Set<Long> categoryIds;
}
