package com.ohgiraffers.section12.dependency.bookstore.complete;

public interface PaymentGateway {

    String pay(Customer customer, int amount);
}
