package com.example.libraryrestapi.dto.publisher;

import lombok.Value;

@Value
public class PublisherResponseDto {
    Long id;
    String name;
    Integer establishmentYear;
}
