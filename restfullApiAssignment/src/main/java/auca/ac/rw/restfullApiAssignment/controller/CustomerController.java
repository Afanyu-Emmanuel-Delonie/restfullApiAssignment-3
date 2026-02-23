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

import auca.ac.rw.restfullApiAssignment.modal.Customer;
import auca.ac.rw.restfullApiAssignment.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<String> saveCustomer(@RequestBody Customer customer) {
        String res = customerService.saveCustomer(customer);
        if (res.contains("Invalid")) {
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        return res.contains("exists")
                ? new ResponseEntity<>(res, HttpStatus.CONFLICT)
                : new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long id) {
        Customer customer = customerService.getCustomerById(id);
        return customer != null ? ResponseEntity.ok(customer) : ResponseEntity.notFound().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        String res = customerService.updateCustomer(id, customer);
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

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {
        String res = customerService.deleteCustomer(id);
        return res.contains("not found")
                ? new ResponseEntity<>(res, HttpStatus.NOT_FOUND)
                : ResponseEntity.ok(res);
    }
}
