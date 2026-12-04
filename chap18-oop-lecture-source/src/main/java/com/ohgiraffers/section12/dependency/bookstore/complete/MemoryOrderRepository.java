package com.ohgiraffers.section12.dependency.bookstore.complete;

import java.util.ArrayList;
import java.util.List;

public class MemoryOrderRepository implements OrderRepository {

    private List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        orders.add(order);
    }

    @Override
    public int count() {
        return orders.size();
    }
}
