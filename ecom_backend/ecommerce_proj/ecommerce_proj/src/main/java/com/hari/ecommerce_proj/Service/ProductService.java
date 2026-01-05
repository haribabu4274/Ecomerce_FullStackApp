package com.hari.ecommerce_proj.Service;

import com.hari.ecommerce_proj.Model.Product;
import com.hari.ecommerce_proj.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {


    @Autowired
    private ProductRepo repo;
    public List<Product> getprod() {
        return repo.findAll();

    }

    public Product getbyprodId(int id) {
        return repo.findById(id).orElse(null);
    }

    public Product addprod(Product product, MultipartFile imageFile) throws IOException {
//        product.setImageName(imageFile.getOriginalFilename());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);
    }


    public Product updateProd(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }


    public List<Product> Searchproducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}
