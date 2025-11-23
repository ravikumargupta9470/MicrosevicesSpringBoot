package com.example.product_service.Service;

import com.example.product_service.Entity.Product;
import com.example.product_service.Model.ProductDTO;
import com.example.product_service.ProductCustomException.ProductCustomException;
import com.example.product_service.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service

public class ServiceImp implements Service{
@Autowired
    ProductRepo productRepo;


    @Override
    public ResponseEntity<ProductDTO> saveProdcut(ProductDTO productDTO) {

        Product product=new Product();
        product.setProductName(productDTO.getProductName());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        Product newproduct=new Product();
        newproduct=productRepo.save(product);
        ProductDTO newproductDto=new ProductDTO();
        newproductDto.setProductName(newproduct.getProductName());
        newproductDto.setPrice(newproduct.getPrice());
        newproductDto.setQuantity(newproduct.getQuantity());

        return new ResponseEntity<>(newproductDto, HttpStatus.OK);
    }

//    @Override
//    public ResponseEntity<List<ProductDTO>> getProduct() {
//
//
//        List<Product>products=productRepo.findAll();
//        List<ProductDTO>productdto=products.stream().map(p->{
//            ProductDTO dto=new ProductDTO();
//            dto.setProductName(p.getProductName());
//            dto.setPrice(p.getPrice());
//            dto.setQuantity(p.getQuantity());
//            return dto;
//
//        }).collect(Collectors.toList());
//        return new ResponseEntity<>(productdto,HttpStatus.OK);
//
//
//    }
@Override
public ResponseEntity<?> getProduct() {


    List<Product>products=productRepo.findAll();
//    List<ProductDTO>productdto=products.stream().map(p->{
//        ProductDTO dto=new ProductDTO();
//        dto.setProductName(p.getProductName());
//        dto.setPrice(p.getPrice());
//        dto.setQuantity(p.getQuantity());
//        return dto;
//
//    }).collect(Collectors.toList());
    return new ResponseEntity<>(products,HttpStatus.OK);


}
    @Override
    public ResponseEntity<?> deleteproduct(Long Id) {

        Optional<Product> product=productRepo.findById(Id);
        if(product.isPresent())
        {
            Product productD=product.get();
            ProductDTO productDTO=new ProductDTO();
            productDTO.setProductName(productD.getProductName());
            productDTO.setQuantity(productD.getQuantity());
            productDTO.setPrice(productD.getPrice());
            return new ResponseEntity<>(productDTO,HttpStatus.OK);
        }

        return new ResponseEntity<>("product not found",HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<?> searchProduct(Long Id) {

        Product product=productRepo.findById(Id).orElseThrow(()->new ProductCustomException("Product with ID mension not found","Product not found "));
        if(product!=null)
        {

            return new ResponseEntity<>(product,HttpStatus.OK);
        }
        return new ResponseEntity<>("Not found",HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<?> SearchbyAnyfield(String id) {

        Product product=productRepo.searchByAny(id);
        if(product!=null)
        {
            return new ResponseEntity<>(product,HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<>("Sorry not found with prodcyt name",HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<?> UpdateProduct(ProductDTO productDTO,Long id) {

        Optional<Product> product=productRepo.findById(id);
        if(product.isPresent())
        {
            Product product1=product.get();
            product1.setProductName(productDTO.getProductName());
            product1.setQuantity(productDTO.getQuantity());
            product1.setPrice(productDTO.getPrice());
            productRepo.save(product1);
            return new ResponseEntity<>(product1,HttpStatus.CREATED);
        }

        return new ResponseEntity<>("sorry id not found",HttpStatus.NOT_FOUND);


    }

    @Override
    public ResponseEntity<?> ReduceQuantity(Long id) {
        Product product=productRepo.findById(id).orElseThrow(()->new ProductCustomException("prodcut not found","Not found"));

        if(product!=null)
        {
            product.setQuantity(product.getQuantity()-1);
            Product product1=productRepo.save(product);

            return new ResponseEntity<>(product1,HttpStatus.OK);
        }
        return new ResponseEntity<>("Item not found or no stock",HttpStatus.BAD_REQUEST);
    }
}
