package com.devesh.product.dto.Req;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductReq {

    private int productId;

    private String productName;

    private String description;

    private String status;

    private double price;


    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ProductReq() {
    }

    public ProductReq(int productId, String productName, String description, String status, double price) {
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.status = status;
        this.price = price;
    }

    //    private LocalDate createDate;


}
