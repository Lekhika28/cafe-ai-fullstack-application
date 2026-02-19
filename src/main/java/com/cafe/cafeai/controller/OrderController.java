package com.cafe.cafeai.controller;

import com.cafe.cafeai.entity.Order;
import com.cafe.cafeai.entity.MenuItem;
import com.cafe.cafeai.repository.OrderRepository;
import com.cafe.cafeai.repository.MenuItemRepository;
import com.cafe.cafeai.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private AIService aiService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> placeOrder(@RequestBody Map<String, Object> orderData) {
        try {
            Order order = new Order();
            String orderNumber = "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            order.setOrderNumber(orderNumber);
            order.setCustomerName((String) orderData.get("customerName"));
            order.setCustomerEmail((String) orderData.get("customerEmail"));
            order.setSpecialInstructions((String) orderData.get("specialInstructions"));

            @SuppressWarnings("unchecked")
            List<Map<String, Object>> items = (List<Map<String, Object>>) orderData.get("items");
            Map<Long, Integer> quantities = new HashMap<>();
            double total = 0.0;

            for (Map<String, Object> item : items) {
                Long itemId = Long.valueOf(item.get("id").toString());
                Integer quantity = Integer.valueOf(item.get("quantity").toString());
                MenuItem menuItem = menuItemRepository.findById(itemId)
                        .orElseThrow(() -> new RuntimeException("Item not found"));
                quantities.put(itemId, quantity);
                order.getItems().add(menuItem);
                total += menuItem.getPrice() * quantity;
            }

            order.setQuantities(quantities);
            order.setTotalAmount(total);

            int queueLength = orderRepository.findByStatus("PENDING").size();
            Map<String, Object> waitPrediction = aiService.predictWaitTime(queueLength + 1);
            int waitTime = (int) waitPrediction.get("optimizedMinutes");

            order.setPredictedWaitTime(waitTime);
            order.setEstimatedReadyTime(LocalDateTime.now().plusMinutes(waitTime));
            order.setOrderTime(LocalDateTime.now());
            order.setStatus("PENDING");

            Order savedOrder = orderRepository.save(order);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("orderNumber", savedOrder.getOrderNumber());
            response.put("waitTime", waitTime);
            response.put("totalAmount", savedOrder.getTotalAmount());
            response.put("message", "Order placed successfully!");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/track/{orderNumber}")
    public ResponseEntity<Order> trackOrder(@PathVariable String orderNumber) {
        Order order = orderRepository.findByOrderNumber(orderNumber);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order);
    }

    @GetMapping("/history")
    public List<Order> getOrderHistory(@RequestParam String email) {
        return orderRepository.findByCustomerEmail(email);
    }
}