package com.ohgiraffers.section10.strategy.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 람다 전략과 실행 중 교체
         *     메소드가 하나뿐인 인터페이스는 클래스를 만들지 않고 람다로 바로 적을 수 있다.
         *     이벤트 기간에만 쓰는 5% 적립을 람다로 만들어 실행 중에 바꿔 끼우고, 끝나면 원래 정책으로 돌린다.
         * */
        PointCard card = new PointCard(new NormalPoint());
        System.out.println("일반 적립: " + card.earn(10000));

        card.setPolicy(amount -> amount * 5 / 100);
        System.out.println("이벤트 적립: " + card.earn(10000));

        card.setPolicy(new NormalPoint());
        System.out.println("이벤트 뒤 적립: " + card.earn(10000));
    }
}