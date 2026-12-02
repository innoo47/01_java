package com.ohgiraffers.section09.facade.bookstore.start;

public class OrderFacade {

    private CardPayAdapter cardPay;
    private MemoryOrderRepository repository;
    private EmailNotifier emailNotifier;

    public OrderFacade(CardPayAdapter cardPay, MemoryOrderRepository repository, EmailNotifier emailNotifier) {
        this.cardPay = cardPay;
        this.repository = repository;
        this.emailNotifier = emailNotifier;
    }

    public void placeOrder(Customer customer, Book book, int quantity) {
        Order order = new Order(customer, book, quantity);
        System.out.println("결제 금액: " + order.getPrice());
        System.out.println("배송비: " + order.getShippingFee());
        book.reserve(quantity);
        if (!cardPay.pay(order)) {
            book.cancelReservation(quantity);
            System.out.println("주문 결과: 결제 실패");
            return;
        }
        repository.save(order);
        emailNotifier.send(order);
        System.out.println("주문 결과: 완료");
    }
}
