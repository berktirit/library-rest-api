package com.example.libraryrestapi.dto.publisher;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter; import lombok.Setter;

@Getter @Setter
public class PublisherCreateDto {
    @NotBlank private String name;
    private Integer establishmentYear;
    private String address;
}
