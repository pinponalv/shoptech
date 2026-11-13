package com.companny.pinponalv.shoptech.service;

import com.companny.pinponalv.shoptech.dto.CategoryIdRequest;
import com.companny.pinponalv.shoptech.dto.ProductUpdateRequest;
import com.companny.pinponalv.shoptech.dto.ProductsRequest;
import com.companny.pinponalv.shoptech.dto.ProductsResponse;
import com.companny.pinponalv.shoptech.model.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface IProductService {
    ProductsResponse addProduct(ProductsRequest request, MultipartFile file);
    ProductsResponse updateProduct(Long id, ProductUpdateRequest request);
    Page<ProductsResponse> findAllProducts(Pageable pageable);
    ProductsResponse findProductById(Long id);
    Page<ProductsResponse> findAllProductsByCategory(Pageable pageable, Long id);
    void deleteProductById(Long id);
}
