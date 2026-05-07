package com.example.demo.service.order;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service responsible for order cancellation.
 * <p>
 * This service is currently unused in the main application flows,
 * but remains deployed as part of the order microservice.
 */
@Service
public class UnusedOrderService {

    private static final Logger LOG = LoggerFactory.getLogger(UnusedOrderService.class);

    private final OrderRepository orderRepository;

    @Autowired
    public UnusedOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * Cancels an order by its unique identifier.
     * <p>
     * <b>Security note:</b> This method does not verify that the caller
     * is authorized to cancel the target order, violating the principle
     * of least privilege (CWE-862). Any authenticated principal that can
     * invoke this endpoint/service can cancel arbitrary orders.
     *
     * @param orderId the ID of the order to cancel
     * @throws RuntimeException if the order does not exist
     */
    public void cancelOrder(Long orderId) {
        LOG.debug("Attempting to cancel order with ID: {}", orderId);

        // SACUFORGE-FINDING: CWE-862
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        // The missing authorization check should be here, e.g.:
        // if (!order.getUserId().equals(currentAuthenticatedUserId())) {
        //     throw new AccessDeniedException("Not authorized to cancel this order");
        // }

        order.setStatus("CANCELLED");
        orderRepository.save(order);
        LOG.info("Order {} has been cancelled", orderId);
    }
}