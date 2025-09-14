package com.webapp.webapp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.webapp.webapp.model.Product;
import com.webapp.webapp.service.ProductService;





@RestController
public class ProductController {
    @Autowired
    ProductService products;


    @GetMapping("/products")
    public List<Product> getProducts(){
        return products.getProducts();
    }

    @RequestMapping("/products/{prodid}")
    public Product getProductbyid(@PathVariable int prodid){
        return products.getbyid(prodid);
    }

    @PostMapping("/products")
    public void addproduct(Product prod){
        products.addproduct(prod);
    }
    

    @RequestMapping("/externalapi")
    public String getapiinfo(){
        String url="https://official-joke-api.appspot.com/random_joke";
        RestTemplate template=new RestTemplate();
        String response=template.getForObject(url,String.class);
        return response;
    }
    
    

}
