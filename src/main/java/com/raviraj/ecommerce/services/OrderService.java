package com.raviraj.ecommerce.services;

import com.raviraj.ecommerce.repositories.OrderRepository;
import com.raviraj.ecommerce.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class OrderService {
    private OrderRepository orderRepository;
    private ProductRepository productRepository;
}
