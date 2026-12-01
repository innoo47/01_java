package com.ohgiraffers.section07.decorator.basic.icecream.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 상속으로 만든 토핑 조합을 데코레이터로 바꾼다. 모든 단계에서 실행 결과는 그대로다. */
        // TODO 단계 1: IceCream 선언 줄에 implements Dessert를 붙이고, 두 메소드 위에 @Override를 붙인다
        // TODO 단계 2: Dessert를 구현하는 데코레이터 ChocoTopping(+1000원)을 만든다
        // TODO 단계 3: 같은 모양으로 데코레이터 NutTopping(+800원)을 만든다
        // TODO 단계 4: 아래 List<IceCream>과 반복문의 IceCream을 Dessert로 바꾼다
        List<Dessert> menu = new ArrayList<>();
        menu.add(new IceCream());
        // TODO 단계 5: 아래 세 줄을 데코레이터로 감싸는 줄로 바꾼다
        menu.add(new ChocoTopping(new IceCream()));
        menu.add(new NutTopping(new IceCream()));
        menu.add(new NutTopping(new ChocoTopping(new IceCream())));

        for (Dessert item : menu) {
            System.out.println(item.name() + ": " + item.price());
        }
        System.out.println("메뉴 수: " + menu.size());
        // TODO 단계 6: 쓰지 않게 된 ChocoIceCream, NutIceCream, ChocoNutIceCream 파일을 지운다
    }
}