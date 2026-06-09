package com.devesh.product.Repository;

import com.devesh.product.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface ProductDao extends JpaRepository<Product,Integer> {


    @Query("select p from Product as p where p.productId=:productId")
    Product getProduct(@Param("productId") Integer productId);


    @Modifying
    @Transactional
    @Query("UPDATE Product as p " +
            "SET p.status='InActive'" +
            "WHERE  p.productId=:productId")
    int deleteProduct(@Param("productId") Integer productId);


//    @Query("delete " +
//            " from Product as p " +
//            "where p.productId=:productId")



//    @Query("select count(p)>0 from Product as p where p.productId=:productId")

    @Query(" SELECT " +
            "CASE " +
            "WHEN COUNT(p)>0 THEN true " +
            "ELSE false " +
            "END " +
            "From Product p " +
            "WHERE p.productId=:productId")
    boolean checkProductIsExist(@Param("productId") Integer productId);

}
