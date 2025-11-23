package com.example.product_service.Exception;

import com.example.product_service.ProductCustomException.ProductCustomException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalExceptionalHanding extends ResponseEntityExceptionHandler {


    @ExceptionHandler(ProductCustomException.class)
    public ResponseEntity<ExceptionMsg>MyException(ProductCustomException ex)
    {

        ExceptionMsg exmsg=new ExceptionMsg();
        exmsg.setMsg(ex.getMessage());
        exmsg.setErrorcode(ex.getErrocode());

        return new ResponseEntity<>(exmsg,HttpStatus.NOT_FOUND);
    }

}
