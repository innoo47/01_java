package com.ohgiraffers.section09.facade.bookstore.start;

public class EmailNotifier {

    public void send(Order order) {
        System.out.println("이메일 알림: " + order.getCustomer().getName() + "님 주문 " + order.getOrderNumber() + " 완료");
    }
}