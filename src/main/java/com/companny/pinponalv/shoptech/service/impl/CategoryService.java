package com.companny.pinponalv.shoptech.service.impl;

import com.companny.pinponalv.shoptech.dto.CategoryRequest;
import com.companny.pinponalv.shoptech.dto.CategoryResponse;
import com.companny.pinponalv.shoptech.model.Categorys;
import com.companny.pinponalv.shoptech.repository.CategorysRepository;
import com.companny.pinponalv.shoptech.repository.ProductRepository;
import com.companny.pinponalv.shoptech.service.ICategoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {
    private final CategorysRepository categorysRepository;
    private final ProductRepository productRepository;

    @Override
    public CategoryResponse addCategory(CategoryRequest request) {
        if(categorysRepository.existsByName(request.name())){
            throw new IllegalStateException("Ya existe una categoria con este nombre");
        }

        Categorys category = new Categorys();
        category.setName(request.name().trim());

        Categorys saved = categorysRepository.save(category);
        return toCategoryResponse(saved);
    }

    @Transactional
    @Override
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        Categorys category = categorysRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));

        if(!category.getName().equals(request.name()) && categorysRepository.existsByName(request.name())){
            throw new IllegalStateException("Ya existe una categoria con ese nombre");
        }

        category.setName(request.name().trim());
        Categorys saved = categorysRepository.save(category);
        return toCategoryResponse(saved);
    }

    @Override
    public List<CategoryResponse> getCategories() {
        List<Categorys> categories = categorysRepository.findAll();
        List<CategoryResponse> response = new ArrayList<>();
        for (Categorys category : categories) {
            CategoryResponse categoryResponse = new  CategoryResponse(
                    category.getId(),
                    category.getName()
            );
            response.add(categoryResponse);
        }
        return response;
    }

    @Override
    public CategoryResponse getCategory(Long id) {
        Categorys category = categorysRepository
                .findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
        return toCategoryResponse(category);
    }

    @Transactional
    @Override
    public void deleteCategory(Long id) {
        if(!categorysRepository.existsById(id)){
            throw new RuntimeException("Category not found!");
        }

        if(productRepository.existsByCategoryId(id)){
            throw new IllegalStateException("No se puede eliminar una categoría con productos asociados");
        }

        categorysRepository.deleteById(id);
    }

    private CategoryResponse toCategoryResponse(Categorys categorys){
        return new CategoryResponse(
                categorys.getId(),
                categorys.getName()
        );
    }
}
