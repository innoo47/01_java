package com.ohgiraffers.section27.templatemethod.example;

/* 템플릿 메소드를 쓰기 전: 라면을 만드는 순서 전체를 이 클래스가 직접 갖는다. */
public class PlainRamenCook {

    public void cook() {
        System.out.println("물을 끓인다");
        System.out.println("면을 4분 끓인다");
        System.out.println("수프를 넣는다");
        System.out.println("그릇에 담는다");
    }
}