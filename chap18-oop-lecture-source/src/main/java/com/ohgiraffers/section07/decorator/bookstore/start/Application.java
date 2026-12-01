package com.ohgiraffers.section07.decorator.bookstore.start;

public class Application {

    public static void main(String[] args) {

        /* 도서와 고객을 만든다. 고객의 숫자는 할인율(%)이다. */
        Book javaBook = new Book("자바 설계 입문", 18000, 10);
        Book algorithmBook = new Book("알고리즘 첫걸음", 22000, 3);
        Book testBook = new Book("테스트 주도 연습", 25000, 5);
        Customer hong = new Customer("홍길동", 10);
        Customer lee = new Customer("이순신", 5);
        Customer yu = new Customer("유관순", 0);

        /* 선물 포장은 2000원, 빠른 배송은 4000원을 더한다. 주문마다 옵션을 켠다. */
        OrderService orderService = new OrderService();

        System.out.println("[주문 1] 홍길동");
        Order order1 = new Order(hong, javaBook, 2);
        orderService.placeOrder(order1, new GiftWrapOption(new BasePrice()));

        System.out.println("[주문 2] 이순신");
        Order order2 = new Order(lee, algorithmBook, 1);
        orderService.placeOrder(order2, new ExpressOption(new BasePrice()));

        System.out.println("[주문 3] 유관순");
        Order order3 = new Order(yu, testBook, 1);
        orderService.placeOrder(order3, new GiftWrapOption(new ExpressOption(new BasePrice())));


        System.out.println("[주문 4] 홍길동");
        Order order4 = new Order(hong, testBook, 1);
        orderService.placeOrder(order4, new PointOption(new GiftWrapOption(new BasePrice())));

    }
}