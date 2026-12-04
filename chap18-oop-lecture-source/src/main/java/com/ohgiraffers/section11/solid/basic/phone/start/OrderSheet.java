package com.ohgiraffers.section11.solid.basic.phone.start;

public class OrderSheet {

    public void print(String name, String phone) {
        // TODO 단계 2: 아래 String masked 줄의 오른쪽을 new PhoneMasker().mask(phone)으로 바꾼다
        String masked = new PhoneMasker().mask(phone);
        System.out.println("주문서: " + name + " " + masked);
    }
}