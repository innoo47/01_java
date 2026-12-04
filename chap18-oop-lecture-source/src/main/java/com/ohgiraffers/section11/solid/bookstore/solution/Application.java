package com.ohgiraffers.section11.solid.bookstore.solution;

public class Application {

    public static void main(String[] args) {

        /* 종이책 두 권과 전자책 한 권, 고객 셋을 만든다. 고객의 숫자는 할인율(%)이다. */
        Book javaBook = new Book("자바 설계 입문", 18000, 10);
        Book algorithmBook = new Book("알고리즘 첫걸음", 22000, 3);
        EBook cleanCodeBook = new EBook("클린 코드 읽기", 15000);
        AudioBook cleanCodeAudio = new AudioBook("클린 코드 듣기", 13000);
        Customer hong = new Customer("홍길동", 10);
        Customer lee = new Customer("이순신", 5);
        Customer yu = new Customer("유관순", 0);

        OrderService orderService = new OrderService();

        System.out.println("[주문 1] 홍길동");
        orderService.placeOrder(hong, javaBook, 2);

        System.out.println("[주문 2] 유관순");
        orderService.placeOrder(yu, cleanCodeBook, 1);

        System.out.println("[주문 3] 이순신");
        orderService.placeOrder(lee, algorithmBook, 1);

        System.out.println("[주문 4] 유관순");
        orderService.placeOrder(yu, cleanCodeAudio, 1);
    }
}