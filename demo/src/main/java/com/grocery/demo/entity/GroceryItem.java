package com.grocery.demo.entity;
// GroceryItem.java
import jakarta.persistence.*;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "grocery_items")
public class GroceryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;

    // Prefer BigDecimal for money in real apps, but keeping Integer as you used.
    private Integer price;

    // If this is "available stock", keep it here; if it's "ordered quantity",
    // it belongs to the join entity (OrderItem). For now keeping as you wrote.
    private Integer quantity;
}
