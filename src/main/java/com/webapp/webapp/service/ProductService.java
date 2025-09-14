package com.webapp.webapp.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.webapp.webapp.model.Product;

@Service
public class ProductService {
    List<Product> list=new ArrayList<>(Arrays.asList(new Product(1,"Laptop", 10000),
        new Product(2,"Watch", 20000),
        new Product(3,"Bottle",3000)));
    public List<Product> getProducts(){
        return list;
    }

    public Product getbyid(int prodid){
        return list.stream().filter(p->prodid==p.getProductid()).findFirst().get();
    }

    public void addproduct(Product prod){
        list.add(prod);
    }
}
