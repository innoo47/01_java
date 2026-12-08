package com.ohgiraffers.section27.templatemethod.basic.kitchen.start;

public class Application {

    public static void main(String[] args) {

        /* 두 요리 클래스가 같은 순서를 복사해 갖는다. 순서가 바뀌면 두 클래스를 모두 고쳐야 한다. */
        // TODO 단계 1: 요리 순서를 정하는 상위 클래스 Cook을 만든다
        // TODO 단계 4: Cook의 cook() 맨 앞에 「손을 씻는다」를 출력하는 줄을 더한다
        System.out.println("[카레]");
        new CurryCook().cook();

        System.out.println("[볶음밥]");
        new FriedRiceCook().cook();
    }
}