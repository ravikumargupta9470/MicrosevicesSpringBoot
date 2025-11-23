package com.example.product_service.Controller;

import com.example.product_service.Model.ProductDTO;
import com.example.product_service.Service.ServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class Controller {
    @Autowired
    private ServiceImp serv;




    @GetMapping("/")
    public String Hello()
    {

        return "Hello from  product server";
    }

    @PostMapping("/insert")
    public ResponseEntity<ProductDTO>insertProduct(@RequestBody ProductDTO productDTO)
    {
       return serv.saveProdcut(productDTO);
    }

//    @GetMapping("/getall")
//    public ResponseEntity<List<ProductDTO>>getAllProduct()
//    {
//        return serv.getProduct();
//    }
@GetMapping("/getall")
public ResponseEntity<?>getAllProduct()
{
    return serv.getProduct();
}

    @DeleteMapping("/delete/{Id}")
    public ResponseEntity<?>deleteProdcut(@PathVariable Long Id)
    {
        return serv.deleteproduct(Id);
    }

    @GetMapping("/searchbyid/{Id}")
    public ResponseEntity<?>SearchById(@PathVariable Long Id)
    {
        return serv.searchProduct(Id);
    }

    @GetMapping("/searchbyany")
    public ResponseEntity<?>SerchbyCustom(@RequestBody String id)
    {
        return serv.SearchbyAnyfield(id);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?>Update(@RequestBody ProductDTO productDTO,@PathVariable Long id)
    {
        return serv.UpdateProduct(productDTO,id);

    }
    @GetMapping("/reduce/{id}")
    public ResponseEntity<?>ReduceQuantityOfproduct(@PathVariable Long id)
    {
        return serv.ReduceQuantity(id);

    }

}
