package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Customer;
import auca.ac.rw.restfullApiAssignment.modal.Order;
import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.repository.CustomerRepository;
import auca.ac.rw.restfullApiAssignment.repository.OrderRepository;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    public String saveOrder(Order order) {
        String validationError = validateOrder(order);
        if (validationError != null) {
            return validationError;
        }

        if (orderRepository.existsById(order.getId())) {
            return "Order already exists";
        }

        if (orderRepository.existsByOrderNumber(order.getOrderNumber())) {
            return "Order number already exists";
        }

        Optional<Customer> customerOptional = customerRepository.findById(order.getCustomer().getId());
        if (customerOptional.isEmpty()) {
            return "Customer not found";
        }

        Optional<Product> productOptional = productRepository.findById(order.getProduct().getId());
        if (productOptional.isEmpty()) {
            return "Product not found";
        }

        order.setCustomer(customerOptional.get());
        order.setProduct(productOptional.get());
        orderRepository.save(order);
        return "Order saved successfully";
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public String updateOrder(Long id, Order order) {
        Optional<Order> existingOrderOptional = orderRepository.findById(id);
        if (existingOrderOptional.isEmpty()) {
            return "Order not found";
        }

        String validationError = validateOrder(order);
        if (validationError != null) {
            return validationError;
        }

        Order existingOrder = existingOrderOptional.get();
        if (!existingOrder.getOrderNumber().equals(order.getOrderNumber())
                && orderRepository.existsByOrderNumber(order.getOrderNumber())) {
            return "Order number already exists";
        }

        Optional<Customer> customerOptional = customerRepository.findById(order.getCustomer().getId());
        if (customerOptional.isEmpty()) {
            return "Customer not found";
        }

        Optional<Product> productOptional = productRepository.findById(order.getProduct().getId());
        if (productOptional.isEmpty()) {
            return "Product not found";
        }

        existingOrder.setOrderNumber(order.getOrderNumber());
        existingOrder.setQuantity(order.getQuantity());
        existingOrder.setTotalAmount(order.getTotalAmount());
        existingOrder.setOrderStatus(order.getOrderStatus());
        existingOrder.setOrderDate(order.getOrderDate());
        existingOrder.setCustomer(customerOptional.get());
        existingOrder.setProduct(productOptional.get());

        orderRepository.save(existingOrder);
        return "Order updated successfully";
    }

    public String deleteOrder(Long id) {
        boolean orderExists = orderRepository.existsById(id);
        if (orderExists) {
            orderRepository.deleteById(id);
            return "Order deleted successfully";
        }
        return "Order not found";
    }

    private String validateOrder(Order order) {
        if (order == null
                || order.getId() == null
                || order.getOrderNumber() == null
                || order.getOrderNumber().isBlank()
                || order.getQuantity() <= 0
                || order.getTotalAmount() < 0
                || order.getCustomer() == null
                || order.getCustomer().getId() == null
                || order.getProduct() == null
                || order.getProduct().getId() == null) {
            return "Invalid order data";
        }
        return null;
    }
}
