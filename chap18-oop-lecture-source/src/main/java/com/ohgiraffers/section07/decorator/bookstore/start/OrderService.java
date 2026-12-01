package com.ohgiraffers.section07.decorator.bookstore.start;

public class OrderService {

    public void placeOrder(Order order, PriceCalculator priceCalculator) {

        int amount = order.getBook().getPrice() * order.getQuantity();
        int discount = amount * order.getCustomer().getDiscountRate() / 100;
        int afterDiscount = amount - discount;

        int shippingFee = 3000;
        if (afterDiscount >= 30000) {
            shippingFee = 0;
        }
        int basePrice = afterDiscount + shippingFee;
        int price = priceCalculator.calculate(basePrice);

        System.out.println("결제 금액: " + price);
        System.out.println("배송비: " + shippingFee);
        System.out.println("옵션 금액: " + (price - basePrice));
        System.out.println("주문 결과: 완료");
    }
}