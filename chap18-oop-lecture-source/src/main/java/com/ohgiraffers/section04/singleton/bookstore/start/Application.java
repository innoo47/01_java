package com.ohgiraffers.section04.singleton.bookstore.start;

public class Application {

    public static void main(String[] args) {

        /* 도서와 고객을 만든다. 고객의 숫자는 할인율(%)이다. */
        Book javaBook = new Book("자바 설계 입문", 18000, 10);
        Book algorithmBook = new Book("알고리즘 첫걸음", 22000, 3);
        Book testBook = new Book("테스트 주도 연습", 25000, 5);
        Customer kim = new Customer("김하늘", 10);
        Customer lee = new Customer("이준호", 5);
        Customer park = new Customer("박서연", 0);

        /* 온라인 창구와 전화 창구가 주문을 받는다. 주문 번호는 서점 전체에서 한 순서로 매긴다. */
        OrderService onlineService = new OrderService();
        OrderService phoneService = new OrderService();

        System.out.println("[주문 1] 김하늘");
        onlineService.placeOrder(new Order(kim, javaBook, 2));

        System.out.println("[주문 2] 이준호");
        phoneService.placeOrder(new Order(lee, algorithmBook, 1));

        System.out.println("[주문 3] 박서연");
        onlineService.placeOrder(new Order(park, testBook, 1));
    }
}