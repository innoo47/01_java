package com.ohgiraffers.section11.solid.example;

import java.util.ArrayList;
import java.util.List;

public class Application3 {

    public static void main(String[] args) {

        /* Bird 자리에 Penguin을 넣으면 fly()가 예외를 던진다. 하위 클래스가 상위 클래스 자리에서 그대로 동작하지 않는다. */
        List<Bird> birds = new ArrayList<>();
        birds.add(new Bird());
        birds.add(new Penguin());

        for (Bird bird : birds) {
            try {
                System.out.println(bird.name() + " 이동: " + bird.fly());
            } catch (UnsupportedOperationException e) {
                System.out.println(bird.name() + " 이동: 실패 (" + e.getMessage() + ")");
            }
        }
    }
}