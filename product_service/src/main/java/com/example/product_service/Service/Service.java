package com.example.product_service.Service;


import com.example.product_service.Model.ProductDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface Service {

    ResponseEntity<ProductDTO> saveProdcut(ProductDTO productDTO);

//    ResponseEntity<List<ProductDTO>> getProduct();

    ResponseEntity<?> getProduct();
    ResponseEntity<?> deleteproduct(Long Id);

    ResponseEntity<?> searchProduct(Long Id);

    ResponseEntity<?> SearchbyAnyfield(String id);

    ResponseEntity<?> UpdateProduct(ProductDTO productDTO,Long id);

    ResponseEntity<?> ReduceQuantity(Long id);
}
