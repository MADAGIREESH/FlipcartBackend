package com.springboot.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.service.OrderService;

@RestController
@RequestMapping("/flipcart/orders")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class OrderController {
    
    @Autowired
    private OrderService ordersService;
    
    @GetMapping("/user/{userid}")
    public List<Map<String, Object>> getOrdersByUserId(@PathVariable int userid) {
        return ordersService.getOrdersByUserId(userid);
    }
    
    @PostMapping
    public Map<String, Object> placeOrder(@RequestBody Map<String, Object> orderRequest) {
        return ordersService.placeOrder(orderRequest);
    }
    
    @PutMapping("/{orderId}/status")
    public String updateOrderStatus(@PathVariable int orderId, @RequestBody Map<String, String> request) {
        return ordersService.updateOrderStatus(orderId, request.get("status"));
    }
}
