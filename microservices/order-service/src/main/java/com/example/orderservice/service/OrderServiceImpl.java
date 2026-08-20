package com.example.orderservice.service;

import com.example.orderservice.client.ProductClient;
import com.example.orderservice.client.UserClient;
import com.example.orderservice.dto.OrderResponseDTO;
import com.example.orderservice.dto.ProductDTO;
import com.example.orderservice.dto.UserDTO;
import com.example.orderservice.entity.Order;
import com.example.orderservice.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final ProductClient productClient;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderServiceImpl(OrderRepository orderRepository, UserClient userClient, ProductClient productClient, KafkaTemplate<String, String> kafkaTemplate) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
        this.productClient = productClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    @CircuitBreaker(name = "userService", fallbackMethod = "getUserFallback")
    public OrderResponseDTO createOrder(Order order) {
        UserDTO user = userClient.getUserById(order.getUserId());
        ProductDTO product = productClient.getProductById(order.getProductId());

        order.setTotalPrice(product.getPrice() * order.getQuantity());
        order.setStatus("CREATED");
        Order savedOrder = orderRepository.save(order);

        kafkaTemplate.send("order-placed-topic", "Order Placed with ID: " + savedOrder.getId());

        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(savedOrder.getId());
        response.setUser(user);
        response.setProduct(product);
        response.setQuantity(savedOrder.getQuantity());
        response.setTotalPrice(savedOrder.getTotalPrice());
        response.setStatus(savedOrder.getStatus());

        return response;
    }

    public OrderResponseDTO getUserFallback(Order order, Throwable throwable) {
        UserDTO fallbackUser = new UserDTO();
        fallbackUser.setId(order.getUserId());
        fallbackUser.setName("Guest User (Service Temporarily Unavailable)");
        fallbackUser.setEmail("N/A");

        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(0L);
        response.setUser(fallbackUser);
        response.setQuantity(order.getQuantity());
        response.setStatus("PENDING_USER_SERVICE");

        return response;
    }

    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));

        UserDTO user = userClient.getUserById(order.getUserId());
        ProductDTO product = productClient.getProductById(order.getProductId());

        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(order.getId());
        response.setUser(user);
        response.setProduct(product);
        response.setQuantity(order.getQuantity());
        response.setTotalPrice(order.getTotalPrice());
        response.setStatus(order.getStatus());

        return response;
    }
}
