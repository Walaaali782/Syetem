package com.example.demo.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties.Producer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ProductRequest;
import com.example.demo.DTO.ProductSummaryDTO;
import com.example.demo.Entity.Product;
import com.example.demo.Service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
    private ProductService productService;

    @GetMapping
    public List<ProductSummaryDTO> getAll() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductSummaryDTO> getById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(new ProductSummaryDTO(product)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Product create(@RequestBody ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setCode(request.getCode());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        return productService.saveProduct(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductSummaryDTO> update(@PathVariable Long id, @RequestBody ProductRequest request) {
        return productService.getProductById(id)
                .map(existingProduct -> {
                    existingProduct.setName(request.getName());
                    existingProduct.setCode(request.getCode());
                    existingProduct.setPrice(request.getPrice());
                    existingProduct.setStockQuantity(request.getStockQuantity());
                    Product updated = productService.saveProduct(existingProduct);
                    return ResponseEntity.ok(new ProductSummaryDTO(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @GetMapping("/search")
    public List<ProductSummaryDTO> search(@RequestParam String name) {
        return productService.findByName(name);
    }
}
