package com.companny.pinponalv.shoptech.service.impl;

import com.companny.pinponalv.shoptech.dto.CategoryIdRequest;
import com.companny.pinponalv.shoptech.dto.ProductUpdateRequest;
import com.companny.pinponalv.shoptech.dto.ProductsRequest;
import com.companny.pinponalv.shoptech.dto.ProductsResponse;
import com.companny.pinponalv.shoptech.model.Categorys;
import com.companny.pinponalv.shoptech.model.Products;
import com.companny.pinponalv.shoptech.repository.CategorysRepository;
import com.companny.pinponalv.shoptech.repository.ProductRepository;
import com.companny.pinponalv.shoptech.service.IProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {
    private final ProductRepository productRepository;
    private final CategorysRepository categorysRepository;
    private final CloudinaryService cloudinaryService;

    @Override
    public ProductsResponse addProduct(ProductsRequest request, MultipartFile file) {
        Categorys category = resolveCategorys(request.id());

        Products product = new Products();
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setSku(UUID.randomUUID().toString());
        product.setAvailable(true);
        product.setStock(request.stock());
        product.setCategory(category);

        String productPoster = cloudinaryService.uploadImage(file);
        product.setProductImageUrl(productPoster);

        Products savedProduct = productRepository.save(product);

        return new ProductsResponse(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getDescription(),
                savedProduct.getPrice(),
                savedProduct.getSku(),
                savedProduct.getAvailable(),
                savedProduct.getStock(),
                savedProduct.getProductImageUrl(),
                savedProduct.getCategory()
        );
    }

    /*findById carga el producto.
      Cambias varios campos en memoria.
      resolveCategorys busca otra entidad (Categorys).
      save escribe los cambios.*/
    @Override
    @Transactional
    public ProductsResponse updateProduct(Long id, ProductUpdateRequest request) {
        Products product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if(request.name() != null){
            product.setName(request.name());
        }
        if(request.description() != null){
            product.setDescription(request.description());
        }
        if(request.price() != null){
            product.setPrice(request.price());
        }
        if(request.stock() != null){
            product.setStock(request.stock());
        }
        if(request.productImageUrl() != null){
            product.setProductImageUrl(request.productImageUrl());
        }
        if(request.id() != null){
            product.setCategory(resolveCategorys(request.id()));
        }

        Products savedProduct = productRepository.save(product);


        return new  ProductsResponse(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getDescription(),
                savedProduct.getPrice(),
                savedProduct.getSku(),
                savedProduct.getAvailable(),
                savedProduct.getStock(),
                savedProduct.getProductImageUrl(),
                savedProduct.getCategory()
        );
    }

    @Override
    public Page<ProductsResponse> findAllProducts(Pageable pageable) {
        Page<Products> products = productRepository.findAll(pageable);
        List<ProductsResponse> rsponseDTO = new ArrayList<>();

        for(Products product : products.getContent()){
            ProductsResponse response = new ProductsResponse(
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getSku(),
                    product.getAvailable(),
                    product.getStock(),
                    product.getProductImageUrl(),
                    product.getCategory()
            );
            rsponseDTO.add(response);

        }
        return new PageImpl<>(rsponseDTO, pageable, products.getTotalElements());
    }

    @Override
    public ProductsResponse findProductById(Long id) {
        Products product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return new ProductsResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getSku(),
                product.getAvailable(),
                product.getStock(),
                product.getProductImageUrl(),
                product.getCategory()
        );
    }

    @Override
    public Page<ProductsResponse> findAllProductsByCategory(Pageable pageable, Long id) {
        if(!categorysRepository.existsById(id)){
            throw new RuntimeException("Category not found");
        }

        return productRepository.findByCategoryId(id, pageable)
                .map(product -> new ProductsResponse(
                        product.getId(),
                        product.getName(),
                        product.getDescription(),
                        product.getPrice(),
                        product.getSku(),
                        product.getAvailable(),
                        product.getStock(),
                        product.getProductImageUrl(),
                        product.getCategory()
                ));
    }

    @Override
    public void deleteProductById(Long id) {
        if(!productRepository.existsById(id)){
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(id);
    }


    private Categorys resolveCategorys(CategoryIdRequest category){
        return categorysRepository.findById(category.id())
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }
}