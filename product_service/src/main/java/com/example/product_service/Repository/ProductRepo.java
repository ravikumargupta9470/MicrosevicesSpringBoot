package com.example.product_service.Repository;

import com.example.product_service.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepo extends JpaRepository< Product,Long> {


    @Query("SELECT y FROM Product y WHERE y.productName = :id")
    Product searchByAny(@Param("id") String id);
}
