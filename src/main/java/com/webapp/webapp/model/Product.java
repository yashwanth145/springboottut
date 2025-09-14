package com.webapp.webapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    private  int productid;
    private String prodname;
    private int price;
}