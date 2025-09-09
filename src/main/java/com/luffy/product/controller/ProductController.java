package com.luffy.product.controller;

import com.luffy.product.model.Product;
import com.luffy.product.service.ProductService;
import com.luffy.product.utils.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  @PostMapping("/products")
  public  ResponseEntity<SingleResponseWrapper<Product>> createProduct(@RequestBody Product product) {
    Product createdProduct = service.createProduct(product);
    return new ResponseEntity<>(new SingleResponseWrapper<Product>(createdProduct), HttpStatus.CREATED);
  }

  @GetMapping("/products")
  public ResponseEntity<ArrayResponseWrapper<Product>> getAllProducts() {
    return ResponseEntity.ok().body(new ArrayResponseWrapper<Product>(service.getAllProducts()));
  }

  @GetMapping("/products/{id}")
  public ResponseEntity<?> getSingleProduct(@PathVariable(name = "id") int productId) {
    Product product = service.getSingleProduct(productId);

    if (product != null)
      return ResponseEntity.ok().body(new SingleResponseWrapper<Product>(product));
    else
      return new ResponseEntity<>(new MessageResponseWrapper("Product not Found"), HttpStatus.NOT_FOUND);
  }

  @PutMapping("/products/{id}")
  public ResponseEntity<?> updateProduct(@PathVariable(name = "id") int productId, @RequestBody Product product) {
    Product updatedProduct = service.updateProduct(productId, product);

    if (updatedProduct != null)
      return ResponseEntity.ok().body(new SingleResponseWrapper<Product>(updatedProduct));
    else
      return  ResponseEntity.badRequest().body(new MessageResponseWrapper("Product not found to update"));
  }

  @DeleteMapping("/products/{id}")
  public ResponseEntity<?> deleteProduct(@PathVariable(name = "id") int productId) {
    if (service.getSingleProduct(productId) != null) {
      service.deleteProduct(productId);
      return ResponseEntity.ok().body(new MessageResponseWrapper("Product deleted successfully"));
    }
    else
      return  new ResponseEntity<>(new MessageResponseWrapper("Product not found"), HttpStatus.NOT_FOUND);
  }

}