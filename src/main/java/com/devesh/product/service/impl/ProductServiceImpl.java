package com.devesh.product.service.impl;

import com.devesh.product.Repository.ProductDao;
import com.devesh.product.dto.Req.ProductReq;
import com.devesh.product.dto.customRes.MainRes;
import com.devesh.product.entity.Product;
import com.devesh.product.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductDao productDao;


    @Override
    public MainRes createProduct(ProductReq productReq) {
        MainRes mainRes=new MainRes();

        try
        {
            Product product=new Product();
            BeanUtils.copyProperties(productReq,product);
            product.setCreateDate(LocalDate.now());
            productDao.save(product);

            mainRes.setMessage("PRODUCT CREATE SUCCESFULLY");
            mainRes.setResponceCode("200");
            mainRes.setTimeStamp(LocalDateTime.now());

        }catch (Exception e){
            mainRes.setMessage(e.getMessage());
            mainRes.setResponceCode("400");
            mainRes.setTimeStamp(LocalDateTime.now());
        }

        return mainRes;
    }

    @Override
    public List<Product> getAllProducts() {
        List products =productDao.findAll();
        return products;
    }

    @Override
    public Product getProduct(Integer productId) {
        Product product=productDao.getProduct(productId);
        return product;
    }

    @Override
    public MainRes deleteProduct(Integer productId)
    {
        MainRes mainRes=new MainRes();
        try {
            if (productDao.checkProductIsExist(productId)) {
                productDao.deleteProduct(productId);
                mainRes.setTimeStamp(LocalDateTime.now());
                mainRes.setResponceCode("200");
                mainRes.setMessage("Delete Product Succesfully ");
            } else {
                throw new RuntimeException(" PRODUCT NOT FOUND ");
            }
        }catch (Exception e)
        {
            mainRes.setTimeStamp(LocalDateTime.now());
            mainRes.setResponceCode("400");
            mainRes.setMessage(" Product NOT DELETED");
        }
        return mainRes;
    }


}
