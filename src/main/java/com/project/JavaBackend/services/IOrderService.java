package com.project.JavaBackend.services;

import com.project.JavaBackend.DTO.OrderDTO;
import com.project.JavaBackend.customexceptions.DataNotFoundException;
import com.project.JavaBackend.models.Order;

import java.util.List;

public interface IOrderService {
    Order createOrder(OrderDTO orderDTO) throws Exception;
    Order getOrder(Long id);
    Order updateOrder(Long id, OrderDTO orderDTO) throws DataNotFoundException;
    void deleteOrder(Long id);
    List<Order> findByUserId(Long userId);
}

