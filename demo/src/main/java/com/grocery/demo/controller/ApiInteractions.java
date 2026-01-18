package com.grocery.demo.controller;

import com.grocery.demo.entity.Customer;
import com.grocery.demo.entity.GroceryItem;
import com.grocery.demo.entity.OrderManagement;
import com.grocery.demo.repository.CustomerRepository;
import com.grocery.demo.repository.GroceryItemRepository;
import com.grocery.demo.repository.OrderManagementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class ApiInteractions {

    private final CustomerRepository customerRepository;
    private final GroceryItemRepository groceryItemRepository;
    private final OrderManagementRepository orderRepository;

    // ---- Customers ----
    @PostMapping("/customers")
    @ResponseStatus(HttpStatus.CREATED)
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerRepository.save(customer);
    }

    @GetMapping("/customers")
    public List<Customer> listCustomers() {
        return customerRepository.findAll();
    }

    // ---- Grocery Items ----
    @PostMapping("/items")
    @ResponseStatus(HttpStatus.CREATED)
    public GroceryItem createItem(@RequestBody GroceryItem item) {
        return groceryItemRepository.save(item);
    }

    @GetMapping("/items")
    public List<GroceryItem> listItems() {
        return groceryItemRepository.findAll();
    }

    // ---- Orders ----
    // request body example:
    // { "customerId": 1, "itemIds": [2,3] }
    public record CreateOrderRequest(Long customerId, List<Long> itemIds) {}

    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderManagement createOrder(@RequestBody CreateOrderRequest req) {
        Customer customer = customerRepository.findById(req.customerId())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + req.customerId()));

        List<GroceryItem> items = groceryItemRepository.findAllById(req.itemIds());

        OrderManagement order = new OrderManagement();
        order.setCustomer(customer);
        order.setGroceryItems(items);
        order.setDate(new Date());

        int total = items.stream()
                .map(GroceryItem::getPrice)
                .filter(p -> p != null)
                .mapToInt(Integer::intValue)
                .sum();
        order.setTotalPrice(total);

        return orderRepository.save(order);
    }

    @GetMapping("/orders/{orderId}")
    public OrderManagement getOrder(@PathVariable Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
    }

    @GetMapping("/customers/{customerId}/orders")
    public List<OrderManagement> getOrdersForCustomer(@PathVariable Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
