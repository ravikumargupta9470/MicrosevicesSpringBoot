package com.example.Order_service.Service;

import com.example.Order_service.Entity.ProductData;
import com.example.Order_service.External_Api.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@org.springframework.stereotype.Service
public class ServiceImp implements Service {

    @Autowired
    ProductService productService;
    @Override
    public ResponseEntity<?> GetALlproduct() {
        List<ProductData> productdata= productService.getAllProduct().getBody();

        return new ResponseEntity<>(productdata, HttpStatus.OK);

    }

    @Override
    public String Gethi() {


        return productService.Hello();

    }

    @Override
    public ResponseEntity<?> OrderProductforsell(Long id) {

        ProductData productData= (ProductData) productService.ReduceQuantityOfproduct(id).getBody();


        return new ResponseEntity<>(productData,HttpStatus.OK);
    }
}
