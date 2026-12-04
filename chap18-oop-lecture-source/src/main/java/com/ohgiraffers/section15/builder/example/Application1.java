package com.ohgiraffers.section15.builder.example;

public class Application1 {

    public static void main(String[] args) {

        /*
         * 빌더 패턴을 쓰기 전: 값 다섯 개를 생성자 하나로 한꺼번에 넘긴다.
         * */
        Sandwich order1 = new Sandwich("호밀", true, false, "머스터드", 2);
        Sandwich order2 = new Sandwich("호밀", false, true, "머스터드", 2);   // 치즈와 햄의 자리를 바꿔 넣었다

        System.out.println("주문 1: " + order1.describe());
        System.out.println("주문 2: " + order2.describe());
    }
}