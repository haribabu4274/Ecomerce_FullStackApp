package com.hari.ecommerce_proj.Controller;


import com.hari.ecommerce_proj.Model.Product;
import com.hari.ecommerce_proj.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {


    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public List<Product> getProducts() {
        return service.getprod();
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getbyId(@PathVariable int id) {

        Product product=service.getbyprodId(id);
        if(product!=null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)
    {
        try
        {
            Product prodcuct1=service.addprod(product,imageFile);
            return new ResponseEntity<>(prodcuct1, HttpStatus.CREATED);

        }
        catch(Exception e)
        {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);

        }

        
    }

    @GetMapping("product/{id}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int id) {
        Product product=service.getbyprodId(id);
        byte[] image=product.getImageData();

        return ResponseEntity.ok().body(image);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile) throws IOException {
        Product product1 = null;
        try {
            product1 = service.updateProd(id,product,imageFile);
        } catch (IOException e) {
            return new ResponseEntity<>("No product", HttpStatus.BAD_REQUEST);
        }
        if(product1!=null) {
            return new ResponseEntity<>("updated product", HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("No product", HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product=service.getbyprodId(id);
        if(product!=null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("deleted product", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Not product", HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword) {
        List<Product> products=service.Searchproducts(keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

}
