package com.ohgiraffers.section08.observer.bookstore.start;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private int orderSeq = 0;
    private List<OrderListener> listeners = new ArrayList<OrderListener>();

    public void addListener(OrderListener listener) {
        listeners.add(listener);
    }

    public void placeOrder(Customer customer, Book book, int quantity) {

        int amount = book.getPrice() * quantity;
        int discount = amount * customer.getDiscountRate() / 100;
        int afterDiscount = amount - discount;

        int shippingFee = 3000;
        if (afterDiscount >= 30000) {
            shippingFee = 0;
        }
        int price = afterDiscount + shippingFee;
        System.out.println("결제 금액: " + price);
        System.out.println("배송비: " + shippingFee);

        orderSeq++;
        Order order = new Order(customer, "BK-" + String.format("%04d", orderSeq), price);
        System.out.println("주문 번호: " + order.getOrderNumber());
        System.out.println("주문 결과: 완료");

        for(OrderListener listener : listeners){
            listener.onOrderCompleted(order);
        }
    }
}