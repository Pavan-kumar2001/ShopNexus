package com.ecom.ShopNexus.product.service;

import com.ecom.ShopNexus.common.exception.ResourceNotFoundException;
import com.ecom.ShopNexus.product.dto.ProductRequest;
import com.ecom.ShopNexus.product.dto.ProductResponse;
import com.ecom.ShopNexus.product.entity.Product;
import com.ecom.ShopNexus.product.repository.ProductRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product(null,
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock());

        return map(productRepository.save(product));
    }

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return map(product);
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        return map(productRepository.save(product));
    }

    @Override
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public @Nullable List<ProductResponse> createAll(List<ProductRequest> reqs) {

        List<Product> productsToSave=reqs.stream().map(this::mapToProduct).toList();

        List<Product> savedProducts=productRepository.saveAll(productsToSave);

        return savedProducts.stream().map(p->new ProductResponse(p.getId(),p.getName(),p.getDescription(),p.getPrice(),p.getStock())).toList();
    }


    private Product mapToProduct(ProductRequest productRequest) {
        Product product=new Product();
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setStock(productRequest.getStock());
        return product;
    }

    private ProductResponse map(Product p) {
        return new ProductResponse(
                p.getId(), p.getName(), p.getDescription(), p.getPrice(), p.getStock());
    }
}
