package com.ohgiraffers.section08.observer.bookstore.start;

public class AlimtalkNotifier implements OrderListener {
    @Override
    public void onOrderCompleted(Order order) {
        System.out.println("알림톡 알림: " + order.getCustomer().getName() + "님 주문 " + order.getOrderNumber() + " 완료");
    }
}
