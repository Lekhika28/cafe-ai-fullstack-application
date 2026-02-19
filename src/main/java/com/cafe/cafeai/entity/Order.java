package com.cafe.cafeai.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_number", unique = true)
    private String orderNumber;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "customer_email", nullable = false)
    private String customerEmail;

    @ManyToMany
    @JoinTable(
            name = "order_items",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "item_id")
    )
    private List<MenuItem> items = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "order_quantities",
            joinColumns = @JoinColumn(name = "order_id"))
    @MapKeyColumn(name = "item_id")
    @Column(name = "quantity")
    private Map<Long, Integer> quantities = new HashMap<>();

    @Column(nullable = false)
    private Double totalAmount;

    private String status = "PENDING";
    private String specialInstructions;
    private Integer predictedWaitTime;
    private LocalDateTime orderTime = LocalDateTime.now();
    private LocalDateTime estimatedReadyTime;
    private LocalDateTime completedTime;
}