package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    private Order sampleOrder;

    @BeforeEach
    void setUp() {
        sampleOrder = new Order();
        sampleOrder.setId(1L);
        sampleOrder.setCustomerId("CUST-001");
        sampleOrder.setTotalAmount(new BigDecimal("99.99"));
        sampleOrder.setStatus("PENDING");
        sampleOrder.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void createOrder_ShouldSaveAndReturnOrder() {
        when(orderRepository.save(any(Order.class))).thenReturn(sampleOrder);

        Order created = orderService.createOrder(sampleOrder);

        assertNotNull(created);
        assertEquals(sampleOrder.getId(), created.getId());
        assertEquals(sampleOrder.getCustomerId(), created.getCustomerId());
        verify(orderRepository, times(1)).save(sampleOrder);
    }

    @Test
    void getOrderById_WhenOrderExists_ShouldReturnOrder() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(sampleOrder));

        Optional<Order> result = orderService.getOrderById(1L);

        assertTrue(result.isPresent());
        assertEquals(sampleOrder.getId(), result.get().getId());
        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    void getOrderById_WhenOrderDoesNotExist_ShouldReturnEmpty() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Order> result = orderService.getOrderById(99L);

        assertFalse(result.isPresent());
        verify(orderRepository, times(1)).findById(99L);
    }

    @Test
    void updateOrder_ShouldUpdateAndReturnOrder() {
        Order updatedOrder = new Order();
        updatedOrder.setId(1L);
        updatedOrder.setCustomerId("CUST-001");
        updatedOrder.setTotalAmount(new BigDecimal("149.99"));
        updatedOrder.setStatus("SHIPPED");
        updatedOrder.setCreatedAt(sampleOrder.getCreatedAt());

        when(orderRepository.findById(1L)).thenReturn(Optional.of(sampleOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(updatedOrder);

        Order result = orderService.updateOrder(1L, updatedOrder);

        assertNotNull(result);
        assertEquals("SHIPPED", result.getStatus());
        assertEquals(new BigDecimal("149.99"), result.getTotalAmount());
        verify(orderRepository, times(1)).findById(1L);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void updateOrder_WhenOrderNotFound_ShouldThrowException() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> orderService.updateOrder(99L, sampleOrder));
        verify(orderRepository, times(1)).findById(99L);
        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    void deleteOrder_ShouldCallRepositoryDelete() {
        doNothing().when(orderRepository).deleteById(1L);

        orderService.deleteOrder(1L);

        verify(orderRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteOrder_WhenOrderNotFound_ShouldStillCallDelete() {
        // Repository's deleteById does not throw if entity missing; service delegates
        doNothing().when(orderRepository).deleteById(99L);

        assertDoesNotThrow(() -> orderService.deleteOrder(99L));
        verify(orderRepository, times(1)).deleteById(99L);
    }
}