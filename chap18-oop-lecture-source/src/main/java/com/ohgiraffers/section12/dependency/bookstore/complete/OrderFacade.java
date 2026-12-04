package com.ohgiraffers.section12.dependency.bookstore.complete;

import java.util.ArrayList;
import java.util.List;

public class OrderFacade {

    private BookFinder bookFinder;
    private ShippingPolicy shippingPolicy;
    private PaymentGateway paymentGateway;
    private OrderNumberGenerator numberGenerator;
    private OrderRepository orderRepository;
    private List<OrderListener> listeners = new ArrayList<>();

    public OrderFacade(BookFinder bookFinder, ShippingPolicy shippingPolicy, PaymentGateway paymentGateway,
                       OrderNumberGenerator numberGenerator, OrderRepository orderRepository) {
        this.bookFinder = bookFinder;
        this.shippingPolicy = shippingPolicy;
        this.paymentGateway = paymentGateway;
        this.numberGenerator = numberGenerator;
        this.orderRepository = orderRepository;
    }

    public void addListener(OrderListener listener) {
        listeners.add(listener);
    }

    public void placeOrder(Customer customer, String title, int quantity, PriceCalculator priceCalculator) {

        Product product = bookFinder.findByTitle(title);
        if (!product.canSell(quantity)) {
            System.out.println("주문 결과: 재고 부족");
            return;
        }

        Order order = new Order(customer, product, quantity);
        int amount = order.amount();
        int afterDiscount = amount - customer.getDiscountPolicy().discount(amount);
        int shippingFee = shippingPolicy.fee(afterDiscount, product);
        order.setPrice(priceCalculator.calculate(afterDiscount + shippingFee));
        System.out.println("결제 금액: " + order.getPrice());
        System.out.println("배송비: " + shippingFee);

        String approvalNo = paymentGateway.pay(customer, order.getPrice());
        if (approvalNo == null) {
            System.out.println("주문 결과: 결제 실패");
            return;
        }
        System.out.println("결제 승인: " + approvalNo);

        product.sell(quantity);
        order.setOrderNumber(numberGenerator.next());
        orderRepository.save(order);
        System.out.println("주문 번호: " + order.getOrderNumber());

        for (OrderListener listener : listeners) {
            listener.onOrderCompleted(order);
        }
        System.out.println("주문 결과: 완료");
    }
}
