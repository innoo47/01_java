package com.ohgiraffers.section19.flyweight.basic.orchard.start;

public class Application {

    public static void main(String[] args) {

        /* 팩토리가 있지만 부를 때마다 종류 객체를 새로 만든다. 나무 수만큼 종류 객체가 생긴다. */
        FruitTreeTypeFactory factory = new FruitTreeTypeFactory();
        factory.getType("사과나무", "사과").draw(1, 1);
        factory.getType("배나무", "배").draw(2, 3);
        factory.getType("사과나무", "사과").draw(4, 2);
        factory.getType("사과나무", "사과").draw(5, 5);
        factory.getType("배나무", "배").draw(6, 1);
        System.out.println("만든 종류 객체 수: " + factory.getCreatedCount());

        // TODO 단계 3: 감나무 두 그루를 심고, 만든 종류 객체 수를 한 번 더 출력한다
        factory.getType("감나무", "감").draw(3, 6);
        factory.getType("감나무", "감").draw(7, 4);

        System.out.println("만든 종류 객체 수: " + factory.getCreatedCount());
    }
}