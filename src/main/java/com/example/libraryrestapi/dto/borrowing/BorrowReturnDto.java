package com.example.libraryrestapi.dto.borrowing;

import jakarta.validation.constraints.NotNull;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDate;

@Getter @Setter
public class BorrowReturnDto {
    @NotNull private LocalDate returnDate;
}
