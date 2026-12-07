package com.warehouse.service;

import com.warehouse.ds.OrderBST;
import com.warehouse.entity.Customer;
import com.warehouse.entity.Order;
import com.warehouse.entity.OrderItem;
import com.warehouse.entity.Product;
import com.warehouse.repository.CustomerRepository;
import com.warehouse.repository.OrderRepository;
import com.warehouse.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderBST bst = new OrderBST();

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    // Simple request classes for beginner readability
    public static class ItemInput {
        public Long productId;
        public int quantity;
    }

    public static class OrderInput {
        public Long customerId;
        public int priorityLevel;
        public List<ItemInput> items;
    }

    public Order createOrder(OrderInput input) {
        if (input.priorityLevel < 1 || input.priorityLevel > 10) {
            throw new IllegalArgumentException("Priority must be between 1 and 10");
        }

        Customer customer = customerRepository.findById(input.customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        Order order = new Order();
        order.setCustomer(customer);
        order.setPriorityLevel(input.priorityLevel);
        order.setOrderDate(LocalDate.now());

        if (input.items != null) {
            for (ItemInput itemInput : input.items) {
                Product product = productRepository.findById(itemInput.productId)
                        .orElseThrow(() -> new IllegalArgumentException("Product not found"));

                if (product.getStock() < itemInput.quantity) {
                    throw new IllegalArgumentException("Not enough stock for " + product.getName());
                }

                product.setStock(product.getStock() - itemInput.quantity);
                productRepository.save(product);

                OrderItem orderItem = new OrderItem(itemInput.quantity, product, order);
                order.getItems().add(orderItem);
            }
        }

        Order savedOrder = orderRepository.save(order);
        bst.insert(savedOrder);
        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order addOrderToTree(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        bst.insert(order);
        return order;
    }

    public List<Order> getInorder() {
        return bst.inorder();
    }

    public Order getHighest() {
        return bst.findHighest();
    }

    public Order getLowest() {
        return bst.findLowest();
    }
}