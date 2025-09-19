package br.com.narden.ecommerce.controller;

import br.com.narden.ecommerce.model.Product;
import br.com.narden.ecommerce.service.ProductService;
import br.com.narden.ecommerce.userexception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) throws SingleSkuException,
                                                                                    NameProductException,
                                                                                    ProductPriceException,
                                                                                    StockProductException {

        Product savedProduct = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping("/all-products")
    public List<Product> allProducts() {
        return productService.getAllProducts();
    }
}