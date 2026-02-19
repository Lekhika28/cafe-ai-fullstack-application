package com.cafe.cafeai.repository;

import com.cafe.cafeai.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(String status);
    List<Order> findByCustomerEmail(String email);
    Order findByOrderNumber(String orderNumber);

    @Query("SELECT o FROM Order o WHERE DATE(o.orderTime) = CURRENT_DATE")
    List<Order> findTodaysOrders();
}