package com.springboot.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.HomeProducts;
import com.springboot.entity.Orderitem;
import com.springboot.entity.Orders;
import com.springboot.repositories.AddressRepository;
import com.springboot.repositories.HomeProductsRepository;
import com.springboot.repositories.OrderItemRepository;
import com.springboot.repositories.OrderRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepository ordersRepository;
	 @Autowired
	    private OrderItemRepository orderitemRepository;
	    
	    @Autowired
	    private HomeProductsRepository productRepository;
	    
	    @Autowired
	    private AddressRepository addressesRepository;
	    
	    public List<Map<String, Object>> getOrdersByUserId(int userid) {
	        List<Orders> orders = ordersRepository.findByUserid(userid);
	        List<Map<String, Object>> result = new ArrayList<>();
	        
	        for (Orders order : orders) {
	            Map<String, Object> orderData = new HashMap<>();
	            orderData.put("orderid", order.getId());
	            orderData.put("totalprice", order.getTotalprice());
	            orderData.put("status", order.getStatus());
	            orderData.put("paymentmethod", order.getPaymentmethod());
	            orderData.put("createdat", order.getCreatedat());
	            
	            // Get address details
	            addressesRepository.findById(order.getShippingaddressid()).ifPresent(address -> {
	                orderData.put("address", address.getAddressline() + ", " + 
	                    address.getCity() + ", " + address.getState() + " - " + address.getPincode());
	            });
	            
	            // Get order items
	            List<Orderitem> items = orderitemRepository.findByOrderid(order.getId());
	            List<Map<String, Object>> itemsList = new ArrayList<>();
	            
	            for (Orderitem item : items) {
	                Optional<HomeProducts> product = productRepository.findById(item.getProductid());
	                if (product.isPresent()) {
	                    Map<String, Object> itemData = new HashMap<>();
	                    itemData.put("productid", product.get().getId());
	                    itemData.put("productname", product.get().getName());
	                    itemData.put("productimage", product.get().getImage());
	                    itemData.put("quantity", item.getQuantity());
	                    itemData.put("price", item.getPrice());
	                    itemsList.add(itemData);
	                }
	            }
	            
	            orderData.put("items", itemsList);
	            result.add(orderData);
	        }
	        
	        return result;
	    }
	    
	    @Transactional
	    public Map<String, Object> placeOrder(Map<String, Object> orderRequest) {
	        Map<String, Object> response = new HashMap<>();
	        
	        try {
	            // Create order
	            Orders order = new Orders();
	            order.setUserid((Integer) orderRequest.get("userid"));
	            order.setTotalprice((Double) orderRequest.get("totalprice"));
	            order.setStatus("Order Placed");
	            order.setPaymentmethod((String) orderRequest.get("paymentmethod"));
	            order.setShippingaddressid((Integer) orderRequest.get("shippingaddressid"));
	            
	            Orders savedOrder = ordersRepository.save(order);
	            
	            // Create order items
	            @SuppressWarnings("unchecked")
	            List<Map<String, Object>> items = (List<Map<String, Object>>) orderRequest.get("items");
	            
	            for (Map<String, Object> item : items) {
	                Orderitem orderitem = new Orderitem();
	                orderitem.setOrderid(savedOrder.getId());
	                orderitem.setProductid((Integer) item.get("productid"));
	                orderitem.setQuantity((Integer) item.get("quantity"));
	                orderitem.setPrice((Double) item.get("price"));
	                orderitemRepository.save(orderitem);
	            }
	            
	            response.put("success", true);
	            response.put("message", "Order placed successfully");
	            response.put("orderid", savedOrder.getId());
	            
	        } catch (Exception e) {
	            response.put("success", false);
	            response.put("message", "Error: " + e.getMessage());
	        }
	        
	        return response;
	    }
	    
	    public String updateOrderStatus(int orderId, String status) {
	        try {
	            Optional<Orders> order = ordersRepository.findById(orderId);
	            if (order.isPresent()) {
	                Orders existingOrder = order.get();
	                existingOrder.setStatus(status);
	                ordersRepository.save(existingOrder);
	                return "Order status updated successfully";
	            }
	            return "Order not found";
	        } catch (Exception e) {
	            return "Error: " + e.getMessage();
	        }
	    }

}
