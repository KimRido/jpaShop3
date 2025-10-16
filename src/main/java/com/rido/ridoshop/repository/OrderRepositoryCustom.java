package com.rido.ridoshop.repository;

import com.rido.ridoshop.domain.Order;
import com.rido.ridoshop.domain.OrderStatus;

import java.util.List;

public interface OrderRepositoryCustom {

    List<Order> findOrders(String name, OrderStatus status);
}
