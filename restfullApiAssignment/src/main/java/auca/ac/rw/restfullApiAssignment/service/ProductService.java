package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository proRepository;

    public String saveProduct(Product product){
       if (product == null || product.getId() == null || product.getName() == null || product.getName().isBlank()) {
            return "Invalid product data";
       }

       if (product.getId() != null && proRepository.existsById(product.getId())) {
            return "Product already exists";
       }

       if (proRepository.existsByName(product.getName())) {
            return "Product name already exists";
       }

       proRepository.save(product);
       return "Product saved successfully";
    }

    public List<Product> getAllProducts(){
        return proRepository.findAll();
    }

    public Product getProductById(Long id) {
        return proRepository.findById(id).orElse(null);
    }

    public String updateProduct(Long id, Product product){
        Optional<Product> existingProductOptional = proRepository.findById(id);
        if (existingProductOptional.isEmpty()) {
            return "Product not found";
        }

        if (product == null || product.getName() == null || product.getName().isBlank()) {
            return "Invalid product data";
        }

        Product existingProduct = existingProductOptional.get();
        if (!existingProduct.getName().equals(product.getName()) && proRepository.existsByName(product.getName())) {
            return "Product name already exists";
        }

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setStockQuantity(product.getStockQuantity());
        existingProduct.setBrand(product.getBrand());

        proRepository.save(existingProduct);
        return "Product updated successfully";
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
