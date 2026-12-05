package com.companny.pinponalv.shoptech.service.impl;

import com.companny.pinponalv.shoptech.exception.ConflictException;
import com.companny.pinponalv.shoptech.exception.ResourceNotFoundException;
import com.companny.pinponalv.shoptech.dto.CategoryRequest;
import com.companny.pinponalv.shoptech.dto.CategoryResponse;
import com.companny.pinponalv.shoptech.model.Categorys;
import com.companny.pinponalv.shoptech.repository.CategorysRepository;
import com.companny.pinponalv.shoptech.repository.ProductRepository;
import com.companny.pinponalv.shoptech.service.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {
    private final CategorysRepository categorysRepository;
    private final ProductRepository productRepository;

    @Override
    public CategoryResponse addCategory(CategoryRequest request) {
        if(categorysRepository.existsByName(request.name())){
            throw new ConflictException("Ya existe una categoria con este nombre");
        }

        Categorys category = new Categorys();
        category.setName(request.name().trim());

        try {
            return toCategoryResponse(categorysRepository.save(category));
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Ya existe una categoria con este nombre");
        }
    }

    @Transactional
    @Override
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        Categorys category = categorysRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        if(!category.getName().equals(request.name()) && categorysRepository.existsByName(request.name())){
            throw new ConflictException("Ya existe una categoria con ese nombre");
        }

        category.setName(request.name().trim());
        try {
            return toCategoryResponse(categorysRepository.save(category));
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Ya existe una categoria con ese nombre");
        }
    }

    @Override
    public List<CategoryResponse> getCategories() {
        return categorysRepository.findAll().stream()
                .map(this::toCategoryResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategory(Long id) {
        Categorys category = categorysRepository
                .findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return toCategoryResponse(category);
    }

    @Transactional
    @Override
    public void deleteCategory(Long id) {
        if(!categorysRepository.existsById(id)){
            throw new ResourceNotFoundException("Category not found!");
        }

        if(productRepository.existsByCategoryId(id)){
            throw new ConflictException("No se puede eliminar una categoría con productos asociados");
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
