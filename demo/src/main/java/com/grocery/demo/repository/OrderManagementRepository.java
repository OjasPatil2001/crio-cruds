package com.grocery.demo.repository;

import com.grocery.demo.entity.OrderManagement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderManagementRepository extends JpaRepository<OrderManagement, Long> {
    List<OrderManagement> findByCustomerId(Long customerId);
}