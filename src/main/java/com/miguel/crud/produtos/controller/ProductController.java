package com.miguel.crud.produtos.controller;

import com.miguel.crud.produtos.dtos.ProductDto;
import com.miguel.crud.produtos.infrastructure.entitys.Product;
import com.miguel.crud.produtos.infrastructure.repository.ProductRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepository repository;

    @GetMapping
    public ResponseEntity getAllProducts() {
       List<Product> listProducts = repository.findAll();
       return ResponseEntity
               .ok()
               .body(listProducts);
    }
    @GetMapping("/{id}")
    public ResponseEntity getProductById(@PathVariable(value = "id") Integer id) {
        Optional product = repository.findById(id);
        if(product.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        return ResponseEntity.status(HttpStatus.FOUND).body(product.get());
    }

    @PostMapping
    public ResponseEntity save(@RequestBody ProductDto dto) {

        var product = new Product();
        BeanUtils.copyProperties(dto, product);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(repository.save(product));

    }

    @DeleteMapping("/{id}" )
    public ResponseEntity delete(@PathVariable(value = "id") Integer id) {
        Optional<Product> product = repository.findById(id);
        if(product.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        repository.delete(product.get());
        return ResponseEntity.ok().body("Product has been deleted");
    }

    @PutMapping("/{id}" )
    public ResponseEntity update(@PathVariable(value = "id") Integer id, @RequestBody ProductDto dto) {
        Optional<Product> product = repository.findById(id);
        if(product.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        var productModel = product.get();
        BeanUtils.copyProperties(dto, productModel);
        return ResponseEntity.ok().body(repository.save(productModel));
    }
}
