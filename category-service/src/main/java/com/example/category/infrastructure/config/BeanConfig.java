package com.example.category.infrastructure.config;

import com.example.category.application.usecase.*;
import com.example.category.domain.port.CategoryRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public CreateCategoryUseCase createCategoryUseCase(CategoryRepositoryPort repository) {
        return new CreateCategoryUseCase(repository);
    }

    @Bean
    public GetCategoryByIdUseCase getCategoryByIdUseCase(CategoryRepositoryPort repository) {
        return new GetCategoryByIdUseCase(repository);
    }

    @Bean
    public ListCategoriesUseCase listCategoriesUseCase(CategoryRepositoryPort repository) {
        return new ListCategoriesUseCase(repository);
    }

    @Bean
    public UpdateCategoryUseCase updateCategoryUseCase(CategoryRepositoryPort repository) {
        return new UpdateCategoryUseCase(repository);
    }

    @Bean
    public DeleteCategoryUseCase deleteCategoryUseCase(CategoryRepositoryPort repository) {
        return new DeleteCategoryUseCase(repository);
    }
}
