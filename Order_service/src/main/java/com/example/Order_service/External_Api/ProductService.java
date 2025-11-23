package com.example.Order_service.External_Api;

import com.example.Order_service.Entity.ProductData;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@FeignClient(name="product-service" , path="/product")

public interface ProductService {
    @GetMapping("/getall")
    public ResponseEntity<List<ProductData>> getAllProduct();

    @GetMapping("/")
    public String Hello();
    @GetMapping("/reduce/{id}")
    public ResponseEntity<?>ReduceQuantityOfproduct(@PathVariable Long id);

}
