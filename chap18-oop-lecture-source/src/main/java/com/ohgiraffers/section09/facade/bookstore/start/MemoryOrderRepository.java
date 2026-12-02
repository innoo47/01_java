package com.ohgiraffers.section09.facade.bookstore.start;

import java.util.ArrayList;
import java.util.List;

public class MemoryOrderRepository {

    private List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        order.setOrderNumber("BK-" + String.format("%04d", orders.size()));
        System.out.println("주문 번호: " + order.getOrderNumber());
    }
}