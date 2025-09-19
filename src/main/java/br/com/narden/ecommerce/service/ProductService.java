package br.com.narden.ecommerce.service;

import br.com.narden.ecommerce.model.Product;
import br.com.narden.ecommerce.repository.ProductRepository;
import br.com.narden.ecommerce.userexception.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(Product product) throws SingleSkuException,
                                                        NameProductException,
                                                        ProductPriceException,
                                                        StockProductException {

        // SKU deve ser único
        productRepository.findBySku(product.getSku())
                .ifPresent(p -> {
                    try {
                        throw new SingleSkuException("The SKU must be unique");
                    } catch (SingleSkuException e) {
                        throw new RuntimeException(e);
                    }
                });

        if (product.getName() == null || product.getName().isBlank()) {
            throw new NameProductException("The name must not be empty or blank");
        }

        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProductPriceException("The price of product must be greater than zero");
        }

        if (product.getStock() < 0) {
            throw new StockProductException("The quantity of product must be greater than zero");
        }

        return productRepository.save(product);
    }

    public Product getProductById(Long id) throws ProductNotFound{
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("Product Not Found with id: " + id));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product updateProduct(Long id, Product updatedProduct) throws ProductNotFound{
        Product existingProduct = productRepository.findById(id).orElseThrow(() -> new ProductNotFound("Product Not Found"));
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setSku(updatedProduct.getSku());
        existingProduct.setStock(updatedProduct.getStock());
        existingProduct.setPrice(updatedProduct.getPrice());

        return productRepository.save(existingProduct);
    }

    public void deleteProduct(Long id) throws ProductNotFound {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFound("Product not found"));
        log.info("Product finded. Remotion allowed. Id={}", id);

        productRepository.delete(product);
        log.info("Product deleted successfully. Id={}", id);
    }
}
