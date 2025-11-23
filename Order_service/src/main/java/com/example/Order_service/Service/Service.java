package com.example.Order_service.Service;

import org.springframework.http.ResponseEntity;

public interface Service {
    ResponseEntity<?> GetALlproduct();

    String Gethi();

    ResponseEntity<?> OrderProductforsell(Long id);
}
