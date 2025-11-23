package com.example.product_service.ProductCustomException;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCustomException extends RuntimeException{
    private String errocode;

    public ProductCustomException(String msg,String errocode)
    {
        super(msg);
        this.errocode=errocode;
    }
}
