package com.example.demo.service.order;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import java.util.List;
import java.util.Optional;

public interface OrderService {

    /**
     * Creates a new order based on the given request data.
     * @param request the order creation payload
     * @return the created order representation
     */
    OrderResponse createOrder(OrderRequest request);

    /**
     * Retrieves an order by its unique identifier.
     * @param id the order ID
     * @return an Optional containing the order if found, empty otherwise
     */
    Optional<OrderResponse> getOrderById(Long id);

    /**
     * Lists all orders present in the system.
     * @return a list of order representations
     */
    List<OrderResponse> getAllOrders();

    /**
     * Cancels the order with the given ID.
     * @param id the ID of the order to cancel
     */
    void cancelOrder(Long id);
}