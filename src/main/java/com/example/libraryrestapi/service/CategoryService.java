package com.example.libraryrestapi.service;

import com.example.libraryrestapi.domain.Category;
import com.example.libraryrestapi.dto.category.CategoryCreateDto;
import com.example.libraryrestapi.repository.BookRepository;
import com.example.libraryrestapi.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepo;
    private final BookRepository bookRepo;

    public Category create(CategoryCreateDto dto){
        Category c = new Category();
        c.setName(dto.getName());
        c.setDescription(dto.getDescription());
        return categoryRepo.save(c);
    }

    public String delete(Long id){
        Category c = categoryRepo.findById(id).orElseThrow();
        if (bookRepo.existsByCategories_Id(id)){
            return "Bu kategoriye ait kitap var. Bu kategori silinemedi.";
        }
        categoryRepo.delete(c);
        return "Kategori silindi.";
    }
}
