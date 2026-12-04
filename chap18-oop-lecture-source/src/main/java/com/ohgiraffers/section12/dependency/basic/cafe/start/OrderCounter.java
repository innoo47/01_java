package com.ohgiraffers.section12.dependency.basic.cafe.start;

/* 주문 계산대가 일할 바리스타를 안에서 직접 만든다. */
public class OrderCounter {

    private Barista barista;

    // TODO 단계 4: 이제 쓰지 않는 이 기본 생성자를 지운다


    // TODO 단계 2: Barista를 받아 barista에 넣는 생성자 OrderCounter(Barista barista)를 더 만든다


    public OrderCounter(Barista barista) {
        this.barista = barista;
    }

    public void order(String menu) {
        System.out.println("주문: " + menu);
        System.out.println(barista.make(menu));
    }
}