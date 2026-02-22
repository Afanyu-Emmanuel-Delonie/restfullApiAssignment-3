package auca.ac.rw.restfullApiAssignment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // CREATE
    @PostMapping("/save")
    public ResponseEntity<String> saveProduct(@RequestBody Product product) {
        String res = productService.saveProduct(product);
        if (res.contains("Invalid")) {
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        return res.contains("exists") ? 
            new ResponseEntity<>(res, HttpStatus.CONFLICT) : 
            new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    // READ ALL PRODUCTS
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // READ ONE PRODUCT
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return product != null ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
    }

    // UPDATE PRODUCT
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        String res = productService.updateProduct(id, product);
        if (res.contains("not found")) {
            return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
        }
        if (res.contains("exists")) {
            return new ResponseEntity<>(res, HttpStatus.CONFLICT);
        }
        if (res.contains("Invalid")) {
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok(res);
    }

    // DELETE PRODUCT
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        String res = productService.deleteProduct(id);
        return res.contains("not found") ? 
            new ResponseEntity<>(res, HttpStatus.NOT_FOUND) : 
            ResponseEntity.ok(res);
    }
}
