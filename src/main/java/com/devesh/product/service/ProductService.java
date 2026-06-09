package com.devesh.product.service;


import com.devesh.product.dto.Req.ProductReq;
import com.devesh.product.dto.customRes.MainRes;
import com.devesh.product.entity.Product;

import java.util.List;

public interface ProductService {


    MainRes createProduct(ProductReq productReq);

    List<Product> getAllProducts();

    Product getProduct(Integer productId);

    MainRes deleteProduct(Integer productId);
}
