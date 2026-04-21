package com.udemy.spring_project.service;

import com.udemy.spring_project.model.Order;
import com.udemy.spring_project.model.OrderItem;
import com.udemy.spring_project.model.Product;
import com.udemy.spring_project.repository.OrderRepository;
import com.udemy.spring_project.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public void  placeOrder(Order order) {
        orderRepository.save(order);

        for (OrderItem orderItem : order.getOrderItems()) {
            Product product = productRepository.findById(orderItem.getProduct().getId())
                    .orElseThrow();

            if (product.getStock() < orderItem.getQuantity()) {
                throw new RuntimeException("Not enough stock for: " + product.getName());
            }

            product.setStock(product.getStock() - orderItem.getQuantity());
            productRepository.save(product);
        }
    }
}
