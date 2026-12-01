package com.ohgiraffers.section06.proxy.bookstore.solution;

public class Application {

    public static void main(String[] args) {

        /* 도서 목록은 다른 서버에 있다고 가정한다. 조회할 때마다 원격 호출 수가 하나씩 늘어난다. */
        RemoteBookCatalog catalog = new RemoteBookCatalog();
        BookCatalog cachedCatalog = new CachingCatalogProxy(catalog);
        BookCatalog loggingCatalog = new LoggingCatalProxy(cachedCatalog);
        OrderService orderService = new OrderService(loggingCatalog);
        Customer hong = new Customer("홍길동", 10);
        Customer lee = new Customer("이순신", 5);
        Customer yu = new Customer("유관순", 0);

        System.out.println("[주문 1] 홍길동");
        orderService.placeOrder(hong, "자바 설계 입문", 2);

        System.out.println("[주문 2] 이순신");
        orderService.placeOrder(lee, "자바 설계 입문", 1);

        System.out.println("[주문 3] 유관순");
        orderService.placeOrder(yu, "알고리즘 첫걸음", 1);

        System.out.println("[목록 확인]");
        System.out.println("원격 호출 수: " + catalog.getCallCount());

        /* 도서 삭제는 관리자만 해야 한다. 지금은 누가 부르든 삭제된다. */
        BookCatalog staffCatalog = new AdminOnlyCatalogProxy(catalog, "직원");
        BookCatalog adminCatalog = new AdminOnlyCatalogProxy(catalog, "관리자");
        System.out.println("[관리자 작업]");
        System.out.println("직원 도서 삭제: " + staffCatalog.removeBook("테스트 주도 연습"));
        System.out.println("관리자 도서 삭제: " + adminCatalog.removeBook("알고리즘 첫걸음"));
        System.out.println("남은 도서 수: " + catalog.getBookCount());
    }
}