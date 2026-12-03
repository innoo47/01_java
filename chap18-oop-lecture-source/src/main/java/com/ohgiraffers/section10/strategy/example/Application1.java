package com.ohgiraffers.section10.strategy.example;

public class Application1 {

    public static void main(String[] args) {

        /*
         * 전략 패턴
         *     바뀔 수 있는 정책(적립률)을 인터페이스 뒤의 객체로 만들고, 쓰는 쪽(PointCard)이 그 객체를 바꿔 끼운다.
         *     PointCard의 earn 메소드는 정책이 바뀌어도 고치지 않는다.
         * */
        PointCard card = new PointCard(new NormalPoint());
        System.out.println("일반 적립: " + card.earn(10000));

        card.setPolicy(new VipPoint());
        System.out.println("VIP 적립: " + card.earn(10000));
    }
}