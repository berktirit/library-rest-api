package com.example.libraryrestapi.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor
public class Publisher extends BaseEntity {
    @NotBlank
    private String name;
    private Integer establishmentYear;
    private String address;

    @OneToMany(mappedBy = "publisher")
    @JsonIgnore
    private List<Book> books = new ArrayList<>();
}
