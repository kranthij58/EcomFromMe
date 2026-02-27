package com.kranthi.ecommerceExample.controller;

import com.kranthi.ecommerceExample.model.Product;
import com.kranthi.ecommerceExample.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService service;

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product,  @RequestPart("imageFile") MultipartFile imageFile) throws IOException {
        Product newProduct = service.saveOrUpdateProduct(product, imageFile);
        if(newProduct != null){
            return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
        }else{

            return new ResponseEntity<>(newProduct,HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }
    @GetMapping("/product/{productId}")
    public ResponseEntity<?> getProduct(@PathVariable int productId){
        Product product = service.getProduct(productId);
        if(product != null){
            return new ResponseEntity<>(product, HttpStatus.ACCEPTED);
        }else{

            return new ResponseEntity<>(product,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("product/{productId}/image")
    public byte[] getImage(@PathVariable int productId){
        return service.getProduct(productId).getImageData();
    }
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return service.getAllProducts() ;
    }
    @DeleteMapping("/product/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable int productId){
        service.deleteProduct(productId);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PutMapping("/product/{productId}")
    public ResponseEntity<?> upadateProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)  {
        Product updatedProduct = null;

        try {
            updatedProduct = service.saveOrUpdateProduct(product, imageFile);
           return new ResponseEntity<>("Update",HttpStatus.ACCEPTED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }


    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> search(@RequestParam String keyword){
        List<Product> products = service.searchProducts(keyword);
        System.out.println("search" + " " + keyword);

        return new ResponseEntity<>(products,HttpStatus.OK);
    }

}
