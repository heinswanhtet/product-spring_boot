package com.luffy.product.service;

import com.luffy.product.model.Product;
import com.luffy.product.repo.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
  private final ProductRepo product;

  public ProductService(ProductRepo product) {
    this.product = product;
  }

  public List<Product> getAllProducts() {
    return product.findAll();
  }

  public Product createProduct(Product product) {
    return this.product.save(product);
  }

  public Product getSingleProduct(int productId) {
    return product.findById(productId).orElse(null);
  }

  public Product updateProduct(int productId, Product product) {
    if(this.product.existsById(productId)) {
      product.setId(productId);
      return  this.product.save(product);
    }
    else
      return null;
  }

  public void deleteProduct(int productId) {
    this.product.deleteById(productId);
  }
}
