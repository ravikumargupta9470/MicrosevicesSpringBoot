package com.example.Order_service.Repository;

import com.example.Order_service.Entity.ProductData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<ProductData,Long> {
}
