package com.example.libraryrestapi.dto.author;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDate;

@Getter @Setter
public class AuthorCreateDto {
    @NotBlank private String name;
    private LocalDate birthDate;
    private String country;
}
