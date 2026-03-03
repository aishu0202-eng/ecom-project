package com.webproj.ecom_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webproj.ecom_project.model.Product;
import com.webproj.ecom_project.service.Productservice;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@CrossOrigin
//@RequestMapping("/api")
public class ProductController {

    @Autowired
    private Productservice service;

    @RequestMapping("/")
    public String greet(HttpServletRequest request) {
        return "Hello.., welcome" + request.getSession().getId();

    }

    @GetMapping("/csrf-token")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }

    

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK); 
    }


    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id){

        Product product = service.getProductById(id);

        if(product != null)
            return new ResponseEntity<>(product, HttpStatus.FOUND);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
       return new ResponseEntity<>(service.addProduct(product), HttpStatus.CREATED);

    }

    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestBody Product product){
        Product UpdatedProduct = service.updateProduct(id, product);

        if (UpdatedProduct != null)
            return new ResponseEntity<>(UpdatedProduct, HttpStatus.OK);
        else 
            return new ResponseEntity<>("product not found", HttpStatus.BAD_REQUEST);
    
        }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product != null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
        }
}

    
}
