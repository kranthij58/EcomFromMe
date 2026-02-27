package com.kranthi.ecommerceExample.service;


import com.kranthi.ecommerceExample.model.Product;
import com.kranthi.ecommerceExample.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

    public Product saveOrUpdateProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        repo.save(product);
        return repo.findById(product.getId()).orElse(null);
    }

    public Product getProduct(int productId){
        return repo.findById(productId).orElse(null);
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public void deleteProduct(int productId) {
        Product product = repo.findById(productId).orElse(new Product());
        repo.delete(product);
    }

    public List<Product> searchProducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}
