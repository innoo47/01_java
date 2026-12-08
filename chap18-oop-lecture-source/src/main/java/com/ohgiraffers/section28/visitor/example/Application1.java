package com.ohgiraffers.section28.visitor.example;

import java.util.ArrayList;
import java.util.List;

public class Application1 {

    public static void main(String[] args) {

        /* 방문자를 쓰기 전: 먹이 기능이 instanceof로 동물 종류를 묻고, 종류마다 출력할 줄을 고른다. */
        List<Animal> animals = new ArrayList<>();
        animals.add(new Lion());
        animals.add(new Penguin());

        for (Animal animal : animals) {
            if (animal instanceof Lion) {
                System.out.println("사자 먹이: 고기 5kg");
            } else if (animal instanceof Penguin) {
                System.out.println("펭귄 먹이: 생선 2kg");
            }
        }
    }
}