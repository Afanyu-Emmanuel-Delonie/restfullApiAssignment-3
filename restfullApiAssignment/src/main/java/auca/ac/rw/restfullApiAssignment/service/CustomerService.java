package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Customer;
import auca.ac.rw.restfullApiAssignment.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public String saveCustomer(Customer customer) {
        if (customer == null
                || customer.getId() == null
                || customer.getFirstName() == null
                || customer.getFirstName().isBlank()
                || customer.getLastName() == null
                || customer.getLastName().isBlank()
                || customer.getEmail() == null
                || customer.getEmail().isBlank()) {
            return "Invalid customer data";
        }

        if (customerRepository.existsById(customer.getId())) {
            return "Customer already exists";
        }

        if (customerRepository.existsByEmail(customer.getEmail())) {
            return "Customer email already exists";
        }

        customerRepository.save(customer);
        return "Customer saved successfully";
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    public String updateCustomer(Long id, Customer customer) {
        Optional<Customer> existingCustomerOptional = customerRepository.findById(id);
        if (existingCustomerOptional.isEmpty()) {
            return "Customer not found";
        }

        if (customer == null
                || customer.getFirstName() == null
                || customer.getFirstName().isBlank()
                || customer.getLastName() == null
                || customer.getLastName().isBlank()
                || customer.getEmail() == null
                || customer.getEmail().isBlank()) {
            return "Invalid customer data";
        }

        Customer existingCustomer = existingCustomerOptional.get();
        if (!existingCustomer.getEmail().equals(customer.getEmail())
                && customerRepository.existsByEmail(customer.getEmail())) {
            return "Customer email already exists";
        }

        existingCustomer.setFirstName(customer.getFirstName());
        existingCustomer.setLastName(customer.getLastName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhone(customer.getPhone());
        existingCustomer.setAddress(customer.getAddress());

        customerRepository.save(existingCustomer);
        return "Customer updated successfully";
    }

    public String deleteCustomer(Long id) {
        boolean customerExists = customerRepository.existsById(id);
        if (customerExists) {
            customerRepository.deleteById(id);
            return "Customer deleted successfully";
        }
        return "Customer not found";
    }
}
