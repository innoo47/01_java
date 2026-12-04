package com.ohgiraffers.section12.dependency.basic.cafe.start;

public class Application {

    public static void main(String[] args) {

        /* new가 OrderCounter와 Barista 안에 흩어져 있다. 추출 도구를 바꾸려면 Barista를 열어야 한다. */
        // TODO 단계 3: 추출 도구 → 바리스타 → 계산대 순서로 만들어 생성자로 넘긴다
        // TODO 단계 5: 조립 코드의 첫 줄만 고쳐 추출 도구를 HandDrip으로 바꾼다
        CoffeeMaker maker = new HandDrip();
        Barista barista = new Barista(maker);
        OrderCounter counter = new OrderCounter(barista);
        System.out.println("조립 완료");

        counter.order("아메리카노");
    }
}