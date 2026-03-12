package com.greatlearning.greatkart.controller;

import com.greatlearning.greatkart.entity.Product;
import com.greatlearning.greatkart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
//@RequestMapping("/products")
public class ProductController {


    @Autowired
    private ProductRepository productRepository;


    @GetMapping("/products")
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<?> searchProduct(@PathVariable Long id) {
        Optional<Product> product = productRepository.findById(id);
      /*  if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }
        return ResponseEntity.notFound().build();*/
       // return product.map(pr -> ResponseEntity.ok(pr)).orElse(ResponseEntity.notFound().build());
       // return product.map(ResponseEntity.ok(pr)).orElse(ResponseEntity.notFound().build());
        return productRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    // Patch -Update existing resource
    //put- Replace existing resource
    @PatchMapping("/products")
    public Product updateProduct(@RequestBody Product product){

        return productRepository.save(product);
    }

    @DeleteMapping("/products/{id}")
    public void delete(@PathVariable Long id){
        productRepository.deleteById(id);
    }
    @GetMapping("/search-products")
    public ResponseEntity<?> searchByName(@RequestParam String name){
        return productRepository.findByName(name).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
