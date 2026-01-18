package com.grocery.demo.repository;

import com.grocery.demo.entity.GroceryItem;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long>  {

}
