package com.devesh.product.controller;

import com.devesh.product.dto.Req.ProductReq;
import com.devesh.product.dto.customRes.MainRes;
import com.devesh.product.entity.Product;
import com.devesh.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/Product")
public class ProductController {


    @Autowired
    private ProductService productService;


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    private ResponseEntity<MainRes> createProduct(@RequestBody ProductReq productReq)
    {
        MainRes mainRes=productService.createProduct(productReq);
        return new ResponseEntity<MainRes>(mainRes,HttpStatus.OK);
    }


    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    @GetMapping
    private ResponseEntity<List<Product>> getProducts()
    {
        List<Product> products=new ArrayList<>();
        products=productService.getAllProducts();
        return new ResponseEntity<>(products,HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    @GetMapping("/getById/{productId}")
    private ResponseEntity<Product> getProduct(@PathVariable("productId") Integer productId)
    {
        Product product=productService.getProduct(productId);
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_USER')")
    @GetMapping("/deleteProduct/{productId}")
    public ResponseEntity<MainRes> deleteProduct(@PathVariable("productId") Integer productId)
    {
        MainRes mainRes=productService.deleteProduct(productId);
        return new ResponseEntity<>(mainRes,HttpStatus.OK);
    }


}
