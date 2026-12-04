package com.ohgiraffers.section12.dependency.bookstore.complete;

public class Application {

    public static void main(String[] args) {

        /* 조립 코드: 쓸 객체를 모두 여기서 만들고 연결한다. 정책·결제사·저장소를 바꿀 때는 이 부분만 고친다. */
        RemoteBookCatalog remoteCatalog = new RemoteBookCatalog();
        OrderRepository orderRepository = new MemoryOrderRepository();
        OrderFacade orderFacade = new OrderFacade(
                new CachingCatalogProxy(remoteCatalog),
                new FreeOverShipping(30000, 3000),
                new CardPayAdapter(),
                OrderNumberGenerator.getInstance(),
                orderRepository);
        orderFacade.addListener(new EmailNotifier());
        orderFacade.addListener(order -> System.out.println("포인트 적립: " + order.getPrice() / 100));

        Customer kim = new Customer("김하늘", new VipDiscount());
        Customer park = new Customer("박서연", new NoDiscount());
        Customer jang = new Customer("장영실", new StudentDiscount());

        System.out.println("[주문 1] 김하늘");
        orderFacade.placeOrder(kim, "자바 설계 입문", 2, new BasePrice());

        System.out.println("[주문 2] 박서연");
        orderFacade.placeOrder(park, "클린 코드 읽기", 1, new BasePrice());

        System.out.println("[주문 3] 박서연");
        orderFacade.placeOrder(park, "자바 설계 입문", 1, new GiftWrapOption(new BasePrice()));

        System.out.println("[주문 4] 장영실");
        orderFacade.placeOrder(jang, "자바 설계 입문", 1, new BasePrice());

        System.out.println("[목록 확인]");
        System.out.println("원격 호출 수: " + remoteCatalog.getCallCount());
        System.out.println("저장된 주문 수: " + orderRepository.count());
    }
}
