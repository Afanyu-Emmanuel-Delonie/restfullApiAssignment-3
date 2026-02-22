package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository proRepository;

    public String saveProduct(Product product){
       Boolean productExists = proRepository.existsById(product.getId());
       if (productExists) {
           return "Product already exists";
       }else{
         proRepository.save(product);

        return "Product saved successfully";
       }
       
    }

    public List<Product> getAllProducts(){
        return proRepository.findAll();
    }

    public String updateProduct(Long id, Product product){
        Boolean productExists = proRepository.existsById(id);
        if (productExists) {
            Product existingProduct = proRepository.findById(id).get();
            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setCategory(product.getCategory());
            existingProduct.setStockQuantity(product.getStockQuantity());
            existingProduct.setBrand(product.getBrand());

            proRepository.save(existingProduct);
            return "Product updated successfully";
        }else{
            return "Product not found";
        }
    }

    public String deleteProduct(Long id){
        Boolean productExists = proRepository.existsById(id);
        if (productExists) {
            proRepository.deleteById(id);
            return "Product deleted successfully";
        }else{
            return "Product not found";
        }
    }
    
}
