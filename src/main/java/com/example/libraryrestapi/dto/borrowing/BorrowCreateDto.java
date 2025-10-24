package com.example.libraryrestapi.dto.borrowing;

import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDate;

@Getter @Setter
public class BorrowCreateDto {
    @NotBlank private String borrowerName;
    @NotBlank @Email private String borrowerEmail;
    @NotNull  private LocalDate borrowingDate;
}
