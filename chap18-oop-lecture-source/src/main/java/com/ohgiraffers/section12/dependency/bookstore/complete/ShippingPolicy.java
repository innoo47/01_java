package com.ohgiraffers.section12.dependency.bookstore.complete;

public interface ShippingPolicy {

    int fee(int afterDiscount, Product product);
}
