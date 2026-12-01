package com.ohgiraffers.section07.decorator.basic.laptop.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 램 추가 금액을 200000원에서 300000원으로 올린다. RamLaptop 한 파일만 고친다. */
        // TODO 단계 1: 고치기 전에, 결과가 바뀔 메뉴를 표에 예측해 적는다
        List<Laptop> menu = new ArrayList<>();
        menu.add(new Laptop());
        menu.add(new RamLaptop());
        menu.add(new SsdLaptop());
        menu.add(new RamSsdLaptop());

        for (Laptop laptop : menu) {
            System.out.println(laptop.name() + ": " + laptop.price());
        }
    }
}