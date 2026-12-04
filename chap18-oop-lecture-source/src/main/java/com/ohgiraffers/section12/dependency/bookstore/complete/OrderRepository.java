package com.ohgiraffers.section12.dependency.bookstore.complete;

public interface OrderRepository {

    void save(Order order);

    int count();
}
