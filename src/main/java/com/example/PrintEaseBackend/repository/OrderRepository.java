
package com.example.PrintEaseBackend.repository;

import com.example.PrintEaseBackend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
