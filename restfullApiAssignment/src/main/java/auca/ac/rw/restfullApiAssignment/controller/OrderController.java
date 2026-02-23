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

import auca.ac.rw.restfullApiAssignment.modal.Order;
import auca.ac.rw.restfullApiAssignment.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/save")
    public ResponseEntity<String> saveOrder(@RequestBody Order order) {
        String res = orderService.saveOrder(order);
        if (res.contains("Invalid")) {
            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
        }
        if (res.contains("not found")) {
            return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
        }
        return res.contains("exists")
                ? new ResponseEntity<>(res, HttpStatus.CONFLICT)
                : new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateOrder(@PathVariable Long id, @RequestBody Order order) {
        String res = orderService.updateOrder(id, order);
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
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {
        String res = orderService.deleteOrder(id);
        return res.contains("not found")
                ? new ResponseEntity<>(res, HttpStatus.NOT_FOUND)
                : ResponseEntity.ok(res);
    }
}
