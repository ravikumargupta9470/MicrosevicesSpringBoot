package com.example.Order_service.Controller;


import com.example.Order_service.Service.ServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class Controller {
    @Autowired
    ServiceImp serviceImp;
    @GetMapping("/hello")
    public String HomepageOrder()
    {
        return "hello from order server";
    }

    @GetMapping("/getall")
    public ResponseEntity<?>GetALlProduct()
    {
        return serviceImp.GetALlproduct();
    }

    @GetMapping("/home")
    public String kaka()
    {
       return serviceImp.Gethi();
    }
    @GetMapping("/orderproduct/{id}")
    public ResponseEntity<?>OrderProduct(@PathVariable Long id)
    {
        return serviceImp.OrderProductforsell(id);
    }


}
