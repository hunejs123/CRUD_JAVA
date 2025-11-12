package com.project.JavaBackend.services.impl;

import com.project.JavaBackend.DTO.ProductDTO;
import com.project.JavaBackend.customexceptions.DataNotFoundException;
import com.project.JavaBackend.models.Category;
import com.project.JavaBackend.models.Product;
import com.project.JavaBackend.repositories.CategoryRepository;
import com.project.JavaBackend.repositories.ProductRepository;
import com.project.JavaBackend.services.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {
    private final ProductRepository productRepository;
    @Override
    public Product createProduct(ProductDTO productDTO) throws DataNotFoundException {

        Product newProduct = Product.builder()
                .name(productDTO.getName())
                .price(productDTO.getPrice())
                .thumbnail(productDTO.getThumbnail())
                .description(productDTO.getDescription())
                .build();
        return productRepository.save(newProduct);
    }

    @Override
    public Product getProductById(long productId) throws Exception {
        return productRepository.findById(productId).
                orElseThrow(()-> new DataNotFoundException(
                        "Cannot find product with id ="+productId));
    }

    @Override
    public Page<ProductDTO> getAllProducts(PageRequest pageRequest) {
        Page<Product> productPage = productRepository.findAll(pageRequest);

        // Map sang DTO dùng Builder
        return productPage.map(p -> ProductDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .price(p.getPrice())
                .thumbnail(p.getThumbnail())
                .description(p.getDescription())
                .build()
        );
    }

//    public Page<ProductResponse> getAllProducts(PageRequest pageRequest) {
//        // Lấy danh sách sản phẩm theo trang(page) và giới hạn(limit)
//        return productRepository
//                .findAll(pageRequest)
//                .map(ProductResponse::fromProduct);
//    }

    @Override
    public Product updateProduct(long id, ProductDTO productDTO) throws Exception {
        Product existingProduct = getProductById(id);
        if(existingProduct != null) {
            //copy các thuộc tính từ DTO -> Product
            //Có thể sử dụng ModelMapper
            existingProduct.setName(productDTO.getName());
            existingProduct.setPrice(productDTO.getPrice());
            existingProduct.setDescription(productDTO.getDescription());
            existingProduct.setThumbnail(productDTO.getThumbnail());
            return productRepository.save(existingProduct);
        }
        return null;

    }

    @Override
    public void deleteProduct(long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        optionalProduct.ifPresent(productRepository::delete);
    }


}
