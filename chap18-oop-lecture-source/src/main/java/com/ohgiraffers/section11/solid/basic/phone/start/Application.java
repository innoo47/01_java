package com.ohgiraffers.section11.solid.basic.phone.start;

public class Application {

    public static void main(String[] args) {

        /* 주문서와 송장이 전화번호를 가리는 계산을 따로 한다. 가리는 규칙이 바뀌면 두 곳을 고쳐야 한다. */
        // TODO 단계 1: 전화번호를 받아 가린 글자를 돌려주는 PhoneMasker를 만든다
        // TODO 단계 4: PhoneMasker만 고쳐 가운데 네 자리 대신 뒤 네 자리를 가린다
        String phone = "010-1234-5678";

        new OrderSheet().print("홍길동", phone);
        new DeliveryLabel().print("홍길동", phone);
    }
}