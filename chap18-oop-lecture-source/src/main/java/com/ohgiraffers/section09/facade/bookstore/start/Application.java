package com.ohgiraffers.section09.facade.bookstore.start;

public class Application {

    public static void main(String[] args) {

        Book javaBook = new Book("자바 설계 입문", 18000, 10);
        Book algorithmBook = new Book("알고리즘 첫걸음", 22000, 3);
        Customer hong = new Customer("홍길동", 10);
        Customer lee = new Customer("이순신", 5);
        CardPayAdapter cardPay = new CardPayAdapter();
        MemoryOrderRepository repository = new MemoryOrderRepository();
        EmailNotifier emailNotifier = new EmailNotifier();
        OrderFacade orderFacade = new OrderFacade(cardPay, repository, emailNotifier);

        /* 고객 주문: 금액 계산 → 결제 → 재고 차감 → 저장 → 알림을 실행 클래스가 차례로 부른다. */
        System.out.println("[주문 1] 홍길동");
        orderFacade.placeOrder(hong, javaBook, 2);

        /* 전화 주문: 같은 다섯 단계를 여기서 한 번 더 부른다. */
        System.out.println("[주문 2] 이순신");
        orderFacade.placeOrder(lee, algorithmBook, 1);
    }
}