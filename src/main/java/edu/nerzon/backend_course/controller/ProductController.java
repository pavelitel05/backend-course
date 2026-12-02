package edu.nerzon.backend_course.controller;

import edu.nerzon.backend_course.entity.Product;
import edu.nerzon.backend_course.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<Product> findAll() {
        return productService.findAll();
    }

    @PostMapping
    public Product save(@RequestBody Product product) {
        return productService.create(product);
    }

    @GetMapping("/positions")
    public List<Product> finaAllPositionsByName(@RequestParam String name) {
        return productService.findByAllPositionsByName(name);
    }

}
